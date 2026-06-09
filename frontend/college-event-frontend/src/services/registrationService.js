import api from "../api/axiosConfig";

const registrationService = {

  registerForEvent: async (
    userId,
    eventId
  ) => {

    const response =
      await api.post(

        `/registrations/user/${userId}/event/${eventId}`

      );

    return response.data;
  },

  getRegistrationsForEvent:
    async (eventId) => {

      const response =
        await api.get(

          `/registrations/event/${eventId}`

        );

      return response.data;
    }

};

export default registrationService;