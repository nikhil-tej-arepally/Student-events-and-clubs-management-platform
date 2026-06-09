import api from "../api/axiosConfig";

const attendanceService = {

  markAttendance: async (
    userId,
    eventId
  ) => {

    const response = await api.post(

      `/attendance/user/${userId}/event/${eventId}`

    );

    return response.data;
  },

  getAttendanceForEvent: async (
    eventId
  ) => {

    const response = await api.get(

      `/attendance/event/${eventId}`

    );

    return response.data;
  },

  getMyAttendance: async () => {

    const response = await api.get(

      "/attendance/my"

    );

    return response.data;
  }

};

export default attendanceService;