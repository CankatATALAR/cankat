import React, { useState, useEffect, useRef } from "react";
import { useNavigate, useLocation, useParams } from "react-router-dom";
import styled from "styled-components";
import { FaUserCircle, FaLinkedin } from "react-icons/fa";

import { useCustomer } from "../hooks/useCustomer";
import LogoutButton from "./LogoutButton";
const Header = () => {
  const navigation = useNavigate();
  const location = useLocation();

  const [isUserActionsVisible, setIsUserActionsVisible] = useState(false);
  const [showOverlay, setShowOverlay] = useState(false);
  const [overlayVisible, setOverlayVisible] = useState(false);
  const menuRef = useRef<HTMLDivElement>(null);
  const [menuHeight, setMenuHeight] = useState(0);
  const headerRef = useRef<HTMLDivElement>(null);
  const iconRef = useRef<HTMLButtonElement>(null);

  const { firstName, lastName } = useCustomer();

  const handleNavigate = (path: string) => {
    if (location.pathname === path) {
      window.location.reload();
    } else {
      navigation(path);
    }
    setIsUserActionsVisible(false);
  };

  useEffect(() => {
    if (isUserActionsVisible) {
      setShowOverlay(true);
      // First rAF: ensure overlay is mounted with opacity:0
      // Second rAF: trigger opacity:1 after first paint for smooth transition
      requestAnimationFrame(() => {
        requestAnimationFrame(() => {
          setOverlayVisible(true);
        });
      });
    } else {
      setOverlayVisible(false);
      const timeout = setTimeout(() => setShowOverlay(false), 300);
      return () => clearTimeout(timeout);
    }
  }, [isUserActionsVisible]);

  useEffect(() => {
    if (menuRef.current) {
      setMenuHeight(menuRef.current.offsetHeight);
    }
  }, [isUserActionsVisible]);

  const [headerHeight, setHeaderHeight] = useState(0);
  useEffect(() => {
    if (headerRef.current) {
      setHeaderHeight(headerRef.current.offsetHeight);
    }
  }, []);

  const overlayTop = headerHeight;
  const overlayHeight = `calc(100vh - ${overlayTop}px)`;

  // Reset visibility when clicking outside menu
  useEffect(() => {
    if (!isUserActionsVisible) return;

    const handleClickOutside = (event: MouseEvent) => {
      if (
        !menuRef.current?.contains(event.target as Node) &&
        !iconRef.current?.contains(event.target as Node)
      ) {
        setIsUserActionsVisible(false);
      }
    };

    document.addEventListener("mousedown", handleClickOutside);
    return () => document.removeEventListener("mousedown", handleClickOutside);
  }, [isUserActionsVisible]);

  return (
    <>
      <StyledHeader ref={headerRef}>
        <BrandName onClick={() => navigation("/Home")}>Cankat</BrandName>
        <RightSection>
          <IconButton
            ref={iconRef}
            isActive={isUserActionsVisible}
            onClick={() => {
              setIsUserActionsVisible((prev) => !prev);
            }}
          >
            <FaUserCircle size={32} color="#0077cc" />
            Hesabım
            {isUserActionsVisible && (
              <UserMenuContainer ref={menuRef} role="menu">
                {firstName ? (
                  <>
                    <ActionButton
                      role="menuitem"
                      onClick={() => {
                        navigation("/");
                        setIsUserActionsVisible(false);
                      }}
                    >
                      {`${firstName} ${lastName}`}
                    </ActionButton>
                    <LogoutButton
                      onLogoutComplete={() => setIsUserActionsVisible(false)}
                    >
                      Çıkış Yap
                    </LogoutButton>
                  </>
                ) : (
                  <>
                    <ActionButton
                      role="menuitem"
                      onClick={() => handleNavigate("/login")}
                    >
                      Giriş Yap
                    </ActionButton>
                    <ActionButton
                      role="menuitem"
                      onClick={() => handleNavigate("/signup")}
                    >
                      Üye Ol
                    </ActionButton>
                  </>
                )}
              </UserMenuContainer>
            )}
          </IconButton>
          <ContactInfo>
            <LinkedinIcon
              href="https://www.linkedin.com/in/cankatatalar/"
              target="_blank"
              rel="noopener noreferrer"
              aria-label="LinkedIn Profilim"
            >
              <FaLinkedin size={24} color="#0077cc" />
            </LinkedinIcon>
            <PhoneNumber>+90 531 555 61 68</PhoneNumber>
          </ContactInfo>
        </RightSection>
      </StyledHeader>
      {showOverlay && (
        <Overlay
          top={overlayTop}
          height={overlayHeight}
          visible={overlayVisible}
          onClick={() => setIsUserActionsVisible(false)}
        />
      )}
    </>
  );
};

const Overlay = styled.div<{ top: number; height: string; visible: boolean }>`
  position: fixed;
  cursor: pointer;
  top: ${({ top }) => top}px;
  left: 0;
  width: 100vw;
  height: ${({ height }) => height};
  background-color: rgba(0, 0, 0, 0.3);
  z-index: 100;
  pointer-events: ${({ visible }) => (visible ? "auto" : "none")};
  opacity: ${({ visible }) => (visible ? 1 : 0)};
  transition: opacity 0.3s ease;
`;

const StyledHeader = styled.header`
  position: relative;
  padding: 26px 26px;
  background-color: #545863;
  display: flex;
  justify-content: space-between;
  align-items: center;
  z-index: 120;
`;

const BrandName = styled.div`
  font-weight: 500;
  font-size: 2.7rem;
  color: #0077cc;
  cursor: pointer;
  user-select: none;
  height: 70px;
  padding-left: 50px;
  position: relative;

  &:hover {
    opacity: 0.8;
  }
`;
const RightSection = styled.div`
  display: flex;
  align-items: center;
  gap: 20px;
`;

const ContactInfo = styled.div`
  display: flex;
  align-items: center;
  gap: 20px;
  transform: translateX(-50px);
  @media (max-width: 768px) {
    transform: translateX(-8vw);
  }

  @media (max-width: 480px) {
    transform: translateX(0);
  }
`;

const LinkedinIcon = styled.a`
  display: flex;
  align-items: center;
  color: #0077cc;
  cursor: pointer;
  transition: opacity 0.3s ease;

  &:hover {
    opacity: 0.7;
  }
`;

const PhoneNumber = styled.a`
  color: #0077cc;
  font-weight: 600;
  text-decoration: none;
  cursor: pointer;
  font-size: 1rem;

  &:hover {
    text-decoration: underline;
  }
`;

const IconButton = styled.button<{ isActive: boolean }>`
  background: none;
  border: none;
  cursor: pointer;

  transform: translateX(-100px);
  @media (max-width: 768px) {
    transform: translateX(-8vw);
  }

  @media (max-width: 480px) {
    transform: translateX(0);
  }

  display: flex;
  user-select: none;
  align-items: center;
  gap: 8px;
  color: #0077cc;
  font-weight: 600;
  font-size: 1.2rem;
  position: relative;

  &:hover {
    opacity: ${({ isActive }) => (isActive ? 1 : 0.8)};
  }
`;

const UserMenuContainer = styled.div`
  position: absolute;
  align-items: center;
  top: 120%;
  left: 50%;
  transform: translateX(-50%);
  background: #545863;
  border: 1px solid #ddd;
  border-radius: 6px;
  padding: 8px;
  width: 140px;
  box-shadow: 0 0 8px rgba(0, 0, 0, 0.1);
  display: flex;
  flex-direction: column;
  gap: 8px;
  z-index: 130;
`;

const UserNameButton = styled.button`
  background: none;
  border: none;
  font-weight: 600;
  text-align: left;
  cursor: pointer;
  padding: 6px 8px;
  font-size: 1rem;
  color: #0077cc;

  &:hover {
    background-color: #e6f0ff;
  }
`;

const ActionButton = styled.button`
  width: 90%;
  padding: 8px;
  font-size: 1.1rem;
  cursor: pointer;
  border-radius: 4px;
  border: 1px solid #0077cc;
  background-color: white;
  color: #0077cc;

  &:hover {
    background-color: #0077cc;
    color: white;
  }
`;

export default Header;
