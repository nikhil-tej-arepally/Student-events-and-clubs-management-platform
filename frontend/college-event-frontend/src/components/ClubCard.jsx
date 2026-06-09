function ClubCard({

  club

}) {

  return (

    <div
      className="card shadow-sm">

      <div
        className="card-body">

        <h5
          className="card-title">

          {club.name}

        </h5>

        <p
          className="card-text">

          {club.description}

        </p>

        <p>

          👨‍🏫
          {" "}
          {club.facultyCoordinator}

        </p>

      </div>

    </div>

  );
}

export default ClubCard;