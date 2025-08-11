import React, { useState } from 'react';
import { useForm } from "react-hook-form";
import { yupResolver } from '@hookform/resolvers/yup';
import * as yup from "yup";
import axios, { AxiosError } from "axios";
import { useNavigate } from 'react-router-dom';

import { BASE_URL } from '../../config/env';
import Header from '../../shared/header';
import styles from './Signup.module.css';

interface SignupFormInputs {
  firstName: string;
  lastName: string;
  email: string;
  password: string;
}

const schema = yup.object({
  firstName: yup.string()
    .required("İsim zorunludur")
    .min(2, "İsim en az 2 karakter olmalıdır"),
  lastName: yup.string()
    .required("Soyisim zorunludur")
    .min(2, "Soyisim en az 2 karakter olmalıdır"),
  email: yup.string()
    .email("Geçerli bir email adresi girin")
    .required("Email zorunludur"),
  password: yup.string()
    .required("Şifre zorunludur")
    .matches(
      /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{6,}$/,
      "Şifre en az 6 karakter, en az bir harf ve bir rakam içermelidir"
    ),
}).required();

const Signup = () => {
  const navigate = useNavigate();
  const [signupError, setSignupError] = useState("");

  const { 
    register, 
    handleSubmit, 
    setError, 
    formState: { errors, isSubmitting },
    clearErrors
  } = useForm<SignupFormInputs>({
    resolver: yupResolver(schema),
    mode: 'onSubmit',
  });

  const handleChange = () => {
    if (Object.keys(errors).length) clearErrors();
    if (signupError) setSignupError("");
  }

  function handleAxiosError(err: AxiosError) {
    const status = err.response?.status;
    const data = err.response?.data as any;

    // Field-level validation errors
    if (data?.errors && typeof data.errors === "object") {
      Object.entries(data.errors).forEach(([field, message]) => {
        setError(field as keyof SignupFormInputs, {
          type: "server",
          message: String(message),
        });
      });
      setSignupError("");
      return;
    }

    if ([400, 401, 403].includes(status ?? 0)) {
      setSignupError("Kayıt işlemi başarısız oldu. Bilgilerinizi kontrol edin.");
      return;
    }

    // Fallback
    setSignupError(data?.message || "Sunucu ile bağlantı kurulurken hata oluştu.");
  }

  const onSubmit = async (data: SignupFormInputs) => {
    try {
      const response = await axios.post(`${BASE_URL}/api/auth/register`, data, {
        headers: {
            'Content-Type': 'application/json',
        }
      });
      console.log('User registered:', response.data);
      navigate("/login");
    } catch (error) {
      if (axios.isAxiosError(error)) {
        handleAxiosError(error);
      } else {
        setSignupError("Beklenmeyen bir hata oluştu.");
      }
    }
  };

  return (
    <div className={styles.container}>
      <Header />
      <h2 className={styles.title}>Üye Ol</h2>
      <form onSubmit={handleSubmit(onSubmit)} noValidate>
        <div>
          <input
            type="text"
            placeholder="İsim"
            {...register("firstName")}
            aria-invalid={!!errors.firstName}
            aria-describedby={errors.firstName ? "firstName-error" : undefined}
            onChange={handleChange}
            className={styles.input}
          />
          {errors.firstName && (
            <p id="firstName-error" role="alert" className={styles.error}>
              {errors.firstName.message}
            </p>
          )}
        </div>

        <div style={{ marginTop: "0.75rem" }}>
          <input
            type="text"
            placeholder="Soyisim"
            {...register("lastName")}
            aria-invalid={!!errors.lastName}
            aria-describedby={errors.lastName ? "lastName-error" : undefined}
            onChange={handleChange}
            className={styles.input}
          />
          {errors.lastName && (
            <p id="lastName-error" role="alert" className={styles.error}>
              {errors.lastName.message}
            </p>
          )}
        </div>

        <div style={{ marginTop: "0.75rem" }}>
          <input
            type="email"
            placeholder="Email"
            {...register("email")}
            aria-invalid={!!errors.email}
            aria-describedby={errors.email ? "email-error" : undefined}
            onChange={handleChange}
            className={styles.input}
          />
          {errors.email && (
            <p id="email-error" role="alert" className={styles.error}>
              {errors.email.message}
            </p>
          )}
        </div>

        <div style={{ marginTop: "0.75rem" }}>
          <input
            type="password"
            placeholder="Şifre"
            {...register("password")}
            aria-invalid={!!errors.password}
            aria-describedby={errors.password ? "password-error" : undefined}
            onInput={handleChange}
            className={styles.input}
          />
          {errors.password && (
            <p id="password-error" role="alert" className={styles.error}>
              {errors.password.message}
            </p>
          )}
        </div>

        <div style={{ marginTop: "1rem" }}>
          <button type="submit" disabled={isSubmitting} className={styles.button}>
            {isSubmitting ? "Kayıt yapılıyor..." : "Kayıt Ol"}
          </button>
          {signupError && (
            <p className={styles.error} role="alert" aria-live="assertive">
              {signupError}
            </p>
          )}
        </div>
      </form>
    </div>
  );
};

export default Signup;
