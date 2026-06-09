import { useState } from "react";

import Navbar from "../components/Navbar";

import attendanceService
from "../services/attendanceService";

import registrationService
from "../services/registrationService";

import { getRole }
from "../utils/authUtils";

function AttendancePage() {

  const role =
    getRole();

  const [eventId,
         setEventId] =
    useState("");

  const [students,
         setStudents] =
    useState([]);

  const [attendanceList,
         setAttendanceList] =
    useState([]);

  const loadStudents =
    async () => {

      try {

        const data =

          await registrationService
            .getRegistrationsForEvent(
              eventId
            );

        setStudents(data);

      } catch(error) {

        console.error(error);

        alert(
          "Failed To Load Students"
        );
      }
    };

  const markAttendance =
    async (
      userId
    ) => {

      try {

        await attendanceService
          .markAttendance(
            userId,
            eventId
          );

        alert(
          "Attendance Marked"
        );

      } catch(error) {

        alert(
          "Attendance Failed"
        );
      }
    };

  return (

    <>

      <Navbar />

      <div className="container mt-4">

        {

          role === "ADMIN" ||

          role === "COORDINATOR"

          ? (

            <>

              <div
                className="card shadow p-4">

                <h2>

                  Attendance Management

                </h2>

                <input

                  className=
                  "form-control mb-3"

                  placeholder=
                  "Enter Event ID"

                  value={eventId}

                  onChange={(e) =>

                    setEventId(
                      e.target.value
                    )

                  }

                />

                <button

                  className=
                  "btn btn-primary"

                  onClick={
                    loadStudents
                  }

                >

                  Load Registered Students

                </button>

              </div>

              <div
                className="mt-4">

                {

                  students.map(

                    (registration) => (

                      <div

                        key={
                          registration.id
                        }

                        className=
                        "card mb-3"

                      >

                        <div
                          className=
                          "card-body d-flex justify-content-between align-items-center">

                          <div>

                            <h5>

                              {
                                registration
                                  .user
                                  .name
                              }

                            </h5>

                            <p>

                              {
                                registration
                                  .user
                                  .email
                              }

                            </p>

                          </div>

                          <button

                            className=
                            "btn btn-success"

                            onClick={() =>

                              markAttendance(

                                registration
                                  .user
                                  .id

                              )

                            }

                          >

                            Mark Present

                          </button>

                        </div>

                      </div>

                    )

                  )

                }

              </div>

            </>

          )

          : (

            <div
              className=
              "card shadow p-4">

              <h2>

                My Attendance

              </h2>

              <p>

                Student attendance
                view will appear here.

              </p>

            </div>

          )

        }

      </div>

    </>

  );
}

export default AttendancePage;