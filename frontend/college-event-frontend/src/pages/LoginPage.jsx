import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

import authService from "../services/authService";

function LoginPage() {

  const [email, setEmail] =
    useState("");

  const [password, setPassword] =
    useState("");

  const navigate =
    useNavigate();

  const handleLogin =
    async (e) => {

      e.preventDefault();

      try {

        const response =
          await authService.login({

            email,
            password

          });

        localStorage.setItem(
          "token",
          response.token
        );

        navigate("/dashboard");

      } catch (error) {

        alert("Login Failed");
      }
    };

  return (

    <div
      className="container d-flex justify-content-center align-items-center"
      style={{ minHeight: "100vh" }}
    >

      <div
        className="card shadow p-4"
        style={{ width: "450px" }}
      >

        <h2 className="text-center mb-4">

          🎓 College Event Platform

        </h2>

        <form onSubmit={handleLogin}>

          <div className="mb-3">

            <label className="form-label">

              Email

            </label>

            <input

              type="email"

              className="form-control"

              placeholder="Enter Email"

              value={email}

              onChange={(e) =>
                setEmail(e.target.value)
              }

            />

          </div>

          <div className="mb-3">

            <label className="form-label">

              Password

            </label>

            <input

              type="password"

              className="form-control"

              placeholder="Enter Password"

              value={password}

              onChange={(e) =>
                setPassword(
                  e.target.value
                )
              }

            />

          </div>

          <button

            type="submit"

            className="btn btn-primary w-100"

          >

            Login

          </button>

        </form>

        <hr />

        <p className="text-center">

          Don't have an account?

          {" "}

          <Link to="/register">

            Register

          </Link>

        </p>

      </div>

    </div>

  );
}

export default LoginPage;