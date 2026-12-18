
import Button from "./Button";
import styles from "./Calculator.module.css";

const buttonValues = [
    ["c", "+-", "%", "/"],
    [7, 8, 9, "*"],
    [4, 5, 6, "-"],
    [1, 2, 3, "+"],
    [0, ".", "="],
];


function ButtonBox({onClick}) {
    return (
        <div className={styles.ButtonBox}>
            {buttonValues.flat().map((btn, index) => (
                <Button key={index} value={btn} 
                onClick={onClick}/>
            ))}
        </div>
    );
}

export default ButtonBox;


