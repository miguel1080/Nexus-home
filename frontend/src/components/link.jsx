import { NavLink } from "react-router-dom";

export default function Link({ children, url }) {
    return(
        <NavLink
          to={url}
          className={({ isActive }) =>
            `text-white font-bold ${isActive ? "underline underline-offset-4" : ""}`
          }
        >
          {children}
        </NavLink>
    )
}
