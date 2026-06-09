import { useEffect, useState }
from "react";

import Navbar
from "../components/Navbar";

import ClubCard
from "../components/ClubCard";

import clubService
from "../services/clubService";

import { getRole }
from "../utils/authUtils";

function ClubsPage() {

  const role =
    getRole();

  const [clubs,
         setClubs] =
    useState([]);

  const [name,
         setName] =
    useState("");

  const [description,
         setDescription] =
    useState("");

  const [facultyCoordinator,
         setFacultyCoordinator] =
    useState("");

  useEffect(() => {

    loadClubs();

  }, []);

  const loadClubs =
    async () => {

      const data =
        await clubService
          .getAllClubs();

      setClubs(data);
    };

  const handleCreateClub =
    async (e) => {

      e.preventDefault();

      try {

        await clubService
          .createClub({

            name,
            description,
            facultyCoordinator

          });

        alert(
          "Club Created"
        );

        loadClubs();

      } catch {

        alert(
          "Failed To Create Club"
        );
      }
    };

  return (

    <>

      <Navbar />

      <div
        className="container mt-4">

        <h1>

          Clubs

        </h1>

        {

          role === "ADMIN"

          &&

          <form
            onSubmit={
              handleCreateClub
            }
          >

            <input
              className="form-control mb-2"
              placeholder="Club Name"
              value={name}
              onChange={(e)=>
                setName(
                  e.target.value
                )
              }
            />

            <input
              className="form-control mb-2"
              placeholder="Description"
              value={description}
              onChange={(e)=>
                setDescription(
                  e.target.value
                )
              }
            />

            <input
              className="form-control mb-2"
              placeholder="Faculty Coordinator"
              value={facultyCoordinator}
              onChange={(e)=>
                setFacultyCoordinator(
                  e.target.value
                )
              }
            />

            <button
              className="btn btn-primary"
            >

              Create Club

            </button>

          </form>

        }

        <hr />

        <div
          className="d-flex flex-wrap gap-3"
        >

          {

            clubs.map(

              club => (

                <ClubCard
                  key={club.id}
                  club={club}
                />

              )

            )

          }

        </div>

      </div>

    </>

  );
}

export default ClubsPage;