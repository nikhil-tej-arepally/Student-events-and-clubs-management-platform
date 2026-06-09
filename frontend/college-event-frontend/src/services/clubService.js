import api from "../api/axiosConfig";

const clubService = {

  getAllClubs: async () => {

    const response =
      await api.get(
        "/clubs"
      );

    return response.data;
  },

  createClub: async (
    clubData
  ) => {

    const response =
      await api.post(
        "/clubs",
        clubData
      );

    return response.data;
  }

};

export default clubService;