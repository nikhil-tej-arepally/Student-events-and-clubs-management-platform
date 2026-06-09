import { useEffect, useState }
from "react";

import Navbar
from "../components/Navbar";

import certificateService
from "../services/certificateService";

function CertificatePage() {

  const [certificates,
         setCertificates] =
    useState([]);

  useEffect(() => {

    loadCertificates();

  }, []);

  const loadCertificates =
    async () => {

      try {

        const data =

          await certificateService
            .getMyCertificates();

        setCertificates(data);

      } catch(error) {

        console.error(error);

        alert(
          "Failed To Load Certificates"
        );
      }
    };

  const downloadCertificate =
    async (eventId) => {

      try {

        const pdf =

          await certificateService
            .downloadCertificate(
              eventId
            );

        const url =
          window.URL.createObjectURL(
            new Blob([pdf])
          );

        const link =
          document.createElement("a");

        link.href = url;

        link.download =
          "certificate.pdf";

        document.body.appendChild(
          link
        );

        link.click();

        link.remove();

      } catch(error) {

        console.error(error);

        alert(
          "Certificate Download Failed"
        );
      }
    };

  return (

    <>

      <Navbar />

      <div
        className="container mt-4">

        <div
          className="card shadow p-4">

          <h2>

            My Certificates

          </h2>

          <p>

            Download certificates
            for attended events

          </p>

        </div>

        <div className="mt-4">

          {

            certificates

              .filter(
                attendance =>
                  attendance.present
              )

              .map(

                attendance => (

                  <div

                    key={
                      attendance.id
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
                            attendance
                              .event
                              .title
                          }

                        </h5>

                      </div>

                      <button

                        className=
                        "btn btn-primary"

                        onClick={() =>

                          downloadCertificate(

                            attendance
                              .event
                              .id

                          )

                        }

                      >

                        Download

                      </button>

                    </div>

                  </div>

                )

              )

          }

        </div>

      </div>

    </>

  );
}

export default CertificatePage;