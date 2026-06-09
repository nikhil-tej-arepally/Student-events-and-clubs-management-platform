import Navbar from "../components/Navbar";

import { Link }
from "react-router-dom";

import { getRole }
from "../utils/authUtils";

function DashboardPage() {

  const role =
    getRole();

  return (

    <>

      <Navbar />

      <div className="container mt-5">

        <h1>

          Welcome Back 👋

        </h1>

        <div className="row mt-4">

          {

            role === "ADMIN"

            &&

            <div className="col-md-3">

              <Link

                className=
                "btn btn-primary w-100"

                to="/clubs"

              >

                Manage Clubs

              </Link>

            </div>

          }

          <div className="col-md-3">

            <Link

              className=
              "btn btn-success w-100"

              to="/events"

            >

              Events

            </Link>

          </div>

          {

            (role === "ADMIN" ||
             role === "COORDINATOR")

            &&

            <div className="col-md-3">

              <Link

                className=
                "btn btn-warning w-100"

                to="/attendance"

              >

                Attendance

              </Link>

            </div>

          }

          <div className="col-md-3">

            <Link

              className=
              "btn btn-info w-100"

              to="/certificates"

            >

              Certificates

            </Link>

          </div>

        </div>

      </div>

    </>

  );
}

export default DashboardPage;