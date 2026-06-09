import { Link } from "react-router-dom";
import { useNavigate } from "react-router-dom";

import { getRole }
from "../utils/authUtils";

function Navbar() {

  const navigate =
    useNavigate();

  const role =
    getRole();

  const handleLogout =
    () => {

      localStorage.removeItem(
        "token"
      );

      navigate("/");
    };

  return (

    <nav
      className="navbar navbar-expand-lg navbar-dark bg-dark"
    >

      <div className="container">

        <Link
          className="navbar-brand"
          to="/dashboard"
        >

          🎓 Event Platform

        </Link>

        <div>

          <Link
            className="btn btn-outline-light me-2"
            to="/events"
          >

            Events

          </Link>

          <Link
            className="btn btn-outline-light me-2"
            to="/certificates"
          >

            Certificates

          </Link>

          {

            role === "ADMIN"

            &&

            <Link
              className="btn btn-outline-light me-2"
              to="/clubs"
            >

              Clubs

            </Link>

          }

          {

            (role === "ADMIN" ||
             role === "COORDINATOR")

            &&

            <Link
              className="btn btn-outline-light me-2"
              to="/attendance"
            >

              Attendance

            </Link>

          }

          <button
            className="btn btn-danger"
            onClick={handleLogout}
          >

            Logout

          </button>

        </div>

      </div>

    </nav>

  );
}

export default Navbar;