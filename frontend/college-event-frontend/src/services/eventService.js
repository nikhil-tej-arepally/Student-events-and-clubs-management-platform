import api from "../api/axiosConfig";

const eventService = {

  getAllEvents: async () => {

    const response =
      await api.get(
        "/events"
      );

    return response.data;
  },

  createEvent: async (
    clubId,
    event
  ) => {

    const response =
      await api.post(

        `/clubs/${clubId}/events`,

        event

      );

    return response.data;
  }

};

export default eventService;