import api from "../api/axiosConfig";

const certificateService = {

  getMyCertificates: async () => {

    const response =
      await api.get(
        "/certificates/my"
      );

    return response.data;
  },

  downloadCertificate: async (
    eventId
  ) => {

    const response =
      await api.get(

        `/certificates/download/${eventId}`,

        {
          responseType: "blob"
        }

      );

    return response.data;
  }

};

export default certificateService;