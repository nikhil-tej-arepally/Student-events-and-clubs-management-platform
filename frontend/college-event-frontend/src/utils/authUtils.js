import { jwtDecode } from "jwt-decode";

export const getUserInfo = () => {

  const token =
    localStorage.getItem(
      "token"
    );

  if (!token)
    return null;

  return jwtDecode(token);
};

export const getRole = () => {

  const user =
    getUserInfo();

  return user?.role;
};

export const getUserId = () => {

  const user =
    getUserInfo();

  return user?.userId;
};