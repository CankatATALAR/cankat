import React from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import styled from "styled-components";

import { BASE_URL } from "../config/env";
import { useCustomer } from "../hooks/useCustomer";

interface LogoutButtonProbs
  extends React.ButtonHTMLAttributes<HTMLButtonElement> {
  onLogoutComplete?: () => void;
}

const LogoutButton: React.FC<LogoutButtonProbs> = ({
  onLogoutComplete,
  children,
  ...probs
}) => {
  const navigate = useNavigate();
  const { setCustomerId, setEmail, setFirstName, setLastName } = useCustomer();

  const handleLogout = async () => {
    try {
      const refreshToken = localStorage.getItem("refreshToken");
      const accessToken = localStorage.getItem("accessToken");
      if (refreshToken && accessToken) {
        const response = await axios.post(
          `${BASE_URL}/api/auth/logout`,
          { refreshToken },
          {
            headers: {
              Authorization: `Bearer ${accessToken}`,
              "Content-Type": "application/json",
            },
          },
        );
        console.log("User logged out:", response.data);
      }
      setCustomerId(null);
      setEmail("");
      setFirstName("");
      setLastName("");
      localStorage.removeItem("accessToken");
      localStorage.removeItem("refreshToken");
      navigate("/login");
    } catch (error) {
      console.error("Logout error: ", error);
    }
  };

  return (
    <StyledLogoutButton onClick={handleLogout} {...probs}>
      {children}
    </StyledLogoutButton>
  );
};

const StyledLogoutButton = styled.button`
  width: 90%;
  padding: 8px;
  font-size: 1.1rem;
  cursor: pointer;
  border-radius: 4px;
  border: 1px solid #0077cc;
  background-color: #0077cc;
  color: white;
`;

export default LogoutButton;
