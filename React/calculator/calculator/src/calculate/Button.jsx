
import styles from "./Calculator.module.css";

const getStyle = (btn) => {
    const className = {
        "=": "equals",
        "-": "opt",
        "+": "opt",
        "/": "opt",
        "*": "opt",
    };

    return className[btn] || "Button";
};

function Button({ value,onClick }) {
    return (
        <button className={styles[getStyle(value)]}
        onClick={() => onClick(value)}>
            {value}
        </button>
    );
}

export default Button;




