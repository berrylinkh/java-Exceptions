import { createBrowserRouter } from "react-router-dom";
import Signup from "../auth/SignUp.jsx";
import Login from "../component1/Login.jsx";
export const router = createBrowserRouter([
    {
        path: "/",
        element: <Products />
    },
    {
        path: "/signup",
        element: <Signup />
    },
    {
        path: "/login",
        element: <Login />
    }
]);