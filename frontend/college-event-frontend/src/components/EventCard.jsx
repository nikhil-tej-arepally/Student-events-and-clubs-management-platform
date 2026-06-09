function EventCard({

  event,

  onRegister

}) {

  return (

    <div
      className="card shadow-sm h-100">

      <div
        className="card-body">

        <div
          className="d-flex justify-content-between align-items-center">

          <h5
            className="card-title mb-0">

            {event.title}

          </h5>

          <span
            className="badge bg-dark">

            ID: {event.id}

          </span>

        </div>

        <hr />

        <p
          className="card-text">

          {event.description}

        </p>

        <p>

          <strong>
            Club:
          </strong>

          {" "}

          {

            event.club
              ? event.club.name
              : "N/A"

          }

        </p>

        <p>

          <strong>
            Venue:
          </strong>

          {" "}

          {event.venue}

        </p>

        <p>

          <strong>
            Date:
          </strong>

          {" "}

          {event.eventDate}

        </p>

        <div
          className="alert alert-secondary p-2">

          Event ID:

          <strong>

            {" "}
            {event.id}

          </strong>

        </div>

        <button

          className=
          "btn btn-primary w-100"

          onClick={() =>

            onRegister(
              event.id
            )

          }

        >

          Register Now

        </button>

      </div>

    </div>

  );
}

export default EventCard;