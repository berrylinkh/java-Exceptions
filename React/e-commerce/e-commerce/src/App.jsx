import { RouterProvider } from "react-router-dom";
import { router } from "./route/router.js";

function App() {
    return <RouterProvider router={router} />;
}

export default App;