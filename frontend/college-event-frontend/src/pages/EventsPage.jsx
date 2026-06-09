import { useEffect, useState } from "react";

import Navbar from "../components/Navbar";

import EventCard from "../components/EventCard";

import eventService from "../services/eventService";

import registrationService from "../services/registrationService";

import clubService from "../services/clubService";

import { getUserId }
from "../utils/authUtils";

import { getRole }
from "../utils/authUtils";

function EventsPage() {

  const role =
    getRole();

  const [events,
         setEvents] =
    useState([]);

  const [clubs,
         setClubs] =
    useState([]);

  const [clubId,
         setClubId] =
    useState("");

  const [title,
         setTitle] =
    useState("");

  const [description,
         setDescription] =
    useState("");

  const [venue,
         setVenue] =
    useState("");

  const [eventDate,
         setEventDate] =
    useState("");

  useEffect(() => {

    loadEvents();

    loadClubs();

  }, []);

  const loadEvents =
    async () => {

      const data =
        await eventService
          .getAllEvents();

      setEvents(data);
    };

  const loadClubs =
    async () => {

      const data =
        await clubService
          .getAllClubs();

      setClubs(data);
    };

  const handleCreateEvent =
    async (e) => {

      e.preventDefault();

      try {

        await eventService
          .createEvent(

            clubId,

            {

              title,

              description,

              venue,

              eventDate

            }

          );

        alert(
          "Event Created"
        );

        setTitle("");
        setDescription("");
        setVenue("");
        setEventDate("");

        loadEvents();

      } catch(error) {

        console.error(error);

        alert(
          "Failed To Create Event"
        );
      }
    };

  const handleRegister =
    async (eventId) => {

      try {

        const userId =
          getUserId();

        await registrationService
          .registerForEvent(

            userId,

            eventId

          );

        alert(
          "Registered Successfully"
        );

      } catch(error) {

        alert(
          "Registration Failed"
        );
      }
    };

  return (

    <>

      <Navbar />

      <div className="container mt-4">

        <h1>

          Events

        </h1>

        {

          role === "COORDINATOR"

          &&

          <div
            className="card shadow p-4 mb-4">

            <h3>

              Create Event

            </h3>

            <form
              onSubmit={
                handleCreateEvent
              }
            >

              <select

                className="form-control mb-2"

                value={clubId}

                onChange={(e)=>

                  setClubId(
                    e.target.value
                  )

                }

              >

                <option value="">

                  Select Club

                </option>

                {

                  clubs.map(

                    club => (

                      <option

                        key={club.id}

                        value={club.id}

                      >

                        {club.name}

                      </option>

                    )

                  )

                }

              </select>

              <input

                className="form-control mb-2"

                placeholder="Event Title"

                value={title}

                onChange={(e)=>

                  setTitle(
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

                placeholder="Venue"

                value={venue}

                onChange={(e)=>

                  setVenue(
                    e.target.value
                  )

                }

              />

              <input

                type="datetime-local"

                className="form-control mb-2"

                value={eventDate}

                onChange={(e)=>

                  setEventDate(
                    e.target.value
                  )

                }

              />

              <button
                className="btn btn-success">

                Create Event

              </button>

            </form>

          </div>

        }

        <div
          className="row">

          {

            events.map(

              event => (

                <div
                  className="col-md-4 mb-3"
                  key={event.id}
                >

                  <EventCard

                    event={event}

                    onRegister={
                      handleRegister
                    }

                  />

                </div>

              )

            )

          }

        </div>

      </div>

    </>

  );
}

export default EventsPage;