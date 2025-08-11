import React, { useEffect, useRef, useState } from "react";
import { useForm } from "react-hook-form";
import { yupResolver } from "@hookform/resolvers/yup";
import * as yup from "yup";
import axios, { AxiosError } from "axios";
import { useNavigate } from "react-router-dom";

import { BASE_URL } from "../../config/env";
import { useCustomer } from "../../hooks/useCustomer";
import Header from "../../shared/header";
import styles from "./Login.module.css"

interface LoginFormInputs {
  email: string;
  password: string;
}

const schema = yup.object({
  email: yup
    .string()
    .email("Geçerli bir email adresi girin")
    .required("Email zorunludur"),
  password: yup
    .string()
    .min(6, "Şifre en az 6 karakter, en az bir harf ve bir rakam içermelidir")
    .required("Şifre zorunludur"),
}).required();

export default function Login() {
  const navigate = useNavigate();
  const [loginError, setLoginError] = useState("");
  const isMounted = useRef(true);

  const {
    register,
    handleSubmit,
    setError,
    reset,
    formState: { errors, isSubmitting },
    clearErrors
  } = useForm<LoginFormInputs>({
    resolver: yupResolver(schema),
    mode: "onSubmit",
  });

  const handleChange = () => {
    if (Object.keys(errors).length) clearErrors();
    if(loginError) setLoginError("");
  }

  const { setCustomerId, setEmail, setFirstName, setLastName } = useCustomer();

  useEffect(() => {
    return () => {
      isMounted.current = false;
    };
  }, []);

  function handleAxiosError(err: AxiosError) {
    const status = err.response?.status;
    const data = err.response?.data as any;

    // Field-level validation errors
    if (data?.errors && typeof data.errors === "object") {
      Object.entries(data.errors).forEach(([field, message]) => {
        setError(field as keyof LoginFormInputs, {
          type: "server",
          message: String(message),
        });
      });
      setLoginError("");
      return;
    }

    // Auth errors
    if ([400, 401, 403].includes(status ?? 0)) {
      setLoginError("Geçersiz email veya şifre.");
      return;
    }

    // Fallback
    setError("email", {
      type: "server",
      message: data?.message || "Sunucu ile bağlantı kurulurken hata oluştu.",
    });
  }

  async function onSubmit(data: LoginFormInputs) {
    try {
      const response = await axios.post(`${BASE_URL}/api/auth/login`, data, {
        headers: { "Content-Type": "application/json" },
      });

      const { accessToken, refreshToken, user } = response.data || {};

      console.log('API Response for sign in:', response.data);

      if (!accessToken || !user) {
        // Defensive fallback
        setError("email" as any, {
          type: "server",
          message: "Giriş başarısız. Lütfen bilgilerinizi kontrol edin.",
        });
        return;
      }

      localStorage.setItem("accessToken", accessToken);
      if (refreshToken) localStorage.setItem("refreshToken", refreshToken);

      axios.defaults.headers.common["Authorization"] = `Bearer ${accessToken}`;

      setCustomerId(user.customerId);
      setEmail(user.email);
      setFirstName(user.firstName);
      setLastName(user.lastName);
      reset();
      navigate("/");
    } catch (err) {
      if (axios.isAxiosError(err)) {
        handleAxiosError(err);
      } else {
        setError("email", {
          type: "server",
          message: "Beklenmeyen bir hata oluştu.",
        });
      }
    }
  }

  return (
    <div className={styles.container}>
      <Header />
      <h2 className={styles.title}>Giriş Yap</h2>
      <form onSubmit={handleSubmit(onSubmit)} noValidate>
        <div>
          <label htmlFor="email" style={{ display: "none" }}>
            Email
          </label>
          <input
            id="email"
            type="email"
            placeholder="Email"
            aria-invalid={!!errors.email}
            aria-describedby={errors.email ? "email-error" : undefined}
            {...register("email")}
            onChange={handleChange}
            //autoComplete="off"
            className={styles.input}
          />
          {errors.email && (
            <p
              id="email-error"
              role="alert"
              className={styles.error}
            >
              {errors.email.message}
            </p>
          )}
        </div>

        <div style={{ marginTop: "0.75rem" }}>
          <label htmlFor="password" style={{ display: "none" }}>
            Şifre
          </label>
          <input
            id="password"
            type="password"
            placeholder="Şifre"
            aria-invalid={!!errors.password}
            aria-describedby={errors.password ? "password-error" : undefined}
            {...register("password")}
            onInput={handleChange}
            className={styles.input}
          />
          {errors.password && (
            <p
              id="password-error"
              role="alert"
              className={styles.error}
            >
              {errors.password.message}
            </p>
          )}
        </div>

        <div style={{ marginTop: "1rem" }}>
          <button type="submit" disabled={isSubmitting} className={styles.button}>
            {isSubmitting ? "Giriş yapılıyor..." : "Giriş Yap"}
          </button>
          <button
            type="button"
            className={styles.button}
            style={{ marginTop: "1rem" }}
            onClick={() => navigate("/signup")}
          >
            Hesap Oluştur
          </button>
          {loginError && (
            <p
              className={styles.error}
              role="alert"
              aria-live="assertive"
            >
              {loginError}
            </p>
          )}
        </div>
      </form>
    </div>
  );
};
