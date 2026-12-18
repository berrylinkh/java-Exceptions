
import Screen from "./Screen";
import ButtonBox from "./ButtonBox";
import styles from "./Calculator.module.css";

function Calculator() {
    let display = "0";
    let storedValue = null;
    let operator = null;
    let startNew = false;

    function buttonClick(value) {
        const screen = document.querySelector(".screen");

        if (!isNaN(value)) {
            if (display === "0" || startNew) {
                display = String(value);
            } else {
                display += value;
            }

            startNew = false;
        }

        else if (value === "c") {
            display = "0";
            storedValue = null;
            operator = null;
            startNew = false;
        }

        else if (value === ".") {
            if (startNew) {
                display = "0.";
                startNew = false;
            } else if (!display.includes(".")) {
                display += ".";
            }
        }

        else if (value === "+-") {
            display = String(Number(display) * -1);
        }

        else if (value === "%") {
            display = String(Number(display) / 100);
        }

        else if (["+", "-", "*", "/"].includes(value)) {
        storedValue = Number(display);
        operator = value;
        startNew = true;
        }

        else if (value === "=") {
            if (operator !== null && storedValue !== null) {
                const currentValue = Number(display);
                let result;

                if (operator === "+") {
                    result = storedValue + currentValue;

                } else if (operator === "-") {
                    result = storedValue - currentValue;

                } else if (operator === "*") {
                    result = storedValue * currentValue;
                    
                } else if (operator === "/") {
                    if (currentValue === 0) {
                        display = "Error";
                    } else {
                        result = storedValue / currentValue;
                    }
                }

                if (result !== undefined) {
                    display = String(result);
                }

                storedValue = null;
                operator = null;
                startNew = true;
            }
        }

        screen.textContent = display;
    }

    return (
        <div className={styles.wrapper}>
            <Screen />
            <ButtonBox onClick={buttonClick} />
        </div>
    );
}

export default Calculator;

