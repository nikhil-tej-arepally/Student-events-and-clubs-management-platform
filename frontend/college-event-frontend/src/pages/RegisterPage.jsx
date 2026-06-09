import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

import authService from "../services/authService";

function RegisterPage() {

  const [name, setName] =
    useState("");

  const [email, setEmail] =
    useState("");

  const [password, setPassword] =
    useState("");

  const navigate =
    useNavigate();

  const handleRegister =
    async (e) => {

      e.preventDefault();

      try {

        await authService.register({

          name,
          email,
          password

        });

        alert(
          "Registration Successful"
        );

        navigate("/");

      } catch (error) {

        alert(
          "Registration Failed"
        );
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

        <h2
          className="text-center mb-4"
        >

          Create Account

        </h2>

        <form
          onSubmit={
            handleRegister
          }
        >

          <div className="mb-3">

            <label className="form-label">

              Name

            </label>

            <input

              className="form-control"

              placeholder="Enter Name"

              value={name}

              onChange={(e) =>
                setName(
                  e.target.value
                )
              }

            />

          </div>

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
                setEmail(
                  e.target.value
                )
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

            className="btn btn-success w-100"

          >

            Register

          </button>

        </form>

        <hr />

        <p className="text-center">

          Already have an account?

          {" "}

          <Link to="/">

            Login

          </Link>

        </p>

      </div>

    </div>

  );
}

export default RegisterPage;