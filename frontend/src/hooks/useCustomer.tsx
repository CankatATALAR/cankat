import React, {
  createContext,
  useContext,
  useState,
  useEffect,
  ReactNode,
} from "react";

interface CustomerContextType {
  customerId: string | null;
  setCustomerId: (id: string | null) => void;
  email: string | null;
  setEmail: (email: string | null) => void;
  firstName: string | null;
  setFirstName: (firstName: string | null) => void;
  lastName: string | null;
  setLastName: (lastName: string | null) => void;
}

const CustomerContext = createContext<CustomerContextType | null>(null);

export const useCustomer = () => {
  const context = useContext(CustomerContext);
  if (!context) {
    throw new Error("useCustomer must be used within a CustomerProvider");
  }
  return context;
};

export const CustomerProvider: React.FC<{ children: ReactNode }> = ({
  children,
}) => {
  const [customerId, setCustomerId] = useState<string | null>(null);
  const [email, setEmail] = useState<string | null>(null);
  const [firstName, setFirstName] = useState<string | null>(null);
  const [lastName, setLastName] = useState<string | null>(null);

  return (
    <CustomerContext.Provider
      value={{
        customerId,
        setCustomerId,
        email,
        setEmail,
        firstName,
        setFirstName,
        lastName,
        setLastName,
      }}
    >
      {children}
    </CustomerContext.Provider>
  );
};
