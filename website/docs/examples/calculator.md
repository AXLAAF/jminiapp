# Building a Simple Calculator with JMiniApp

In this tutorial, we'll create a fully functional calculator application using the JMiniApp framework. This example demonstrates core concepts including DOM manipulation, event handling, and state management.

## Prerequisites

- Basic knowledge of HTML, CSS, and JavaScript
- JMiniApp framework cloned locally
- A text editor (VS Code recommended)

## Step 1: Project Structure Setup

Navigate to the examples directory and create a new folder for your calculator:

```bash
cd examples
mkdir calculator
cd calculator
```

This creates the following structure in your local PC:

```
your-pc/jminiapp-project/jminiapp/examples/calculator/
```

Create three files in this directory:
- `index.html`
- `index.js`
- `README.md`

## Step 2: Create the HTML Structure

Create `index.html` with the following content:

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Simple Calculator</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }

        .calculator {
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
            width: 300px;
        }

        .display {
            background: #333;
            color: #fff;
            font-size: 24px;
            padding: 20px;
            border-radius: 5px;
            text-align: right;
            margin-bottom: 20px;
            min-height: 60px;
            word-wrap: break-word;
            word-break: break-all;
        }

        .buttons {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 10px;
        }

        button {
            padding: 15px;
            font-size: 18px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            background: #f0f0f0;
            color: #333;
            transition: background 0.3s;
        }

        button:hover {
            background: #e0e0e0;
        }

        button.operator {
            background: #667eea;
            color: white;
        }

        button.operator:hover {
            background: #764ba2;
        }

        button.equals {
            grid-column: span 2;
            background: #26a65b;
            color: white;
        }

        button.equals:hover {
            background: #1e8449;
        }

        button.clear {
            grid-column: span 2;
            background: #e74c3c;
            color: white;
        }

        button.clear:hover {
            background: #c0392b;
        }
    </style>
</head>
<body>
    <div class="calculator">
        <div class="display" id="display">0</div>
        <div class="buttons">
            <button class="clear" onclick="clearDisplay()">C</button>
            <button class="operator" onclick="appendOperator('/')">/</button>
            <button class="operator" onclick="appendOperator('*')">*</button>

            <button onclick="appendNumber('7')">7</button>
            <button onclick="appendNumber('8')">8</button>
            <button onclick="appendNumber('9')">9</button>
            <button class="operator" onclick="appendOperator('-')">-</button>

            <button onclick="appendNumber('4')">4</button>
            <button onclick="appendNumber('5')">5</button>
            <button onclick="appendNumber('6')">6</button>
            <button class="operator" onclick="appendOperator('+')">+</button>

            <button onclick="appendNumber('1')">1</button>
            <button onclick="appendNumber('2')">2</button>
            <button onclick="appendNumber('3')">3</button>
            <button onclick="appendNumber('.')">.</button>

            <button onclick="appendNumber('0')">0</button>
            <button class="equals" onclick="calculate()">=</button>
        </div>
    </div>

    <script src="index.js"></script>
</body>
</html>
```

**Key HTML Elements:**

- `#display` - Shows the current calculation value
- `.buttons` - Grid container for all buttons
- `onclick` handlers - Connect buttons to JavaScript functions

## Step 3: Implement the JavaScript Logic

Create `index.js` with the following code:

```javascript
let display = document.getElementById('display');
let currentValue = '0';
let previousValue = '';
let operation = null;
let shouldResetDisplay = false;

function updateDisplay() {
    display.textContent = currentValue;
}

function appendNumber(number) {
    if (shouldResetDisplay) {
        currentValue = number;
        shouldResetDisplay = false;
    } else {
        if (currentValue === '0' && number !== '.') {
            currentValue = number;
        } else if (number === '.' && currentValue.includes('.')) {
            return;
        } else {
            currentValue += number;
        }
    }
    updateDisplay();
}

function appendOperator(op) {
    if (operation !== null) {
        calculate();
    }
    previousValue = currentValue;
    operation = op;
    shouldResetDisplay = true;
}

function calculate() {
    if (operation === null || shouldResetDisplay) {
        return;
    }
    let result;
    const prev = parseFloat(previousValue);
    const current = parseFloat(currentValue);
    switch (operation) {
        case '+':
            result = prev + current;
            break;
        case '-':
            result = prev - current;
            break;
        case '*':
            result = prev * current;
            break;
        case '/':
            result = prev / current;
            break;
        default:
            return;
    }
    currentValue = result.toString();
    operation = null;
    shouldResetDisplay = true;
    updateDisplay();
}

function clearDisplay() {
    currentValue = '0';
    previousValue = '';
    operation = null;
    shouldResetDisplay = false;
    updateDisplay();
}
```

**Key Functions:**

- `appendNumber()` - Adds digits to the display
- `appendOperator()` - Sets the operation and prepares for the next number
- `calculate()` - Performs the arithmetic operation
- `clearDisplay()` - Resets all values

## Step 4: Understanding the State Management

The calculator maintains state through these variables:

| Variable | Purpose |
|----------|---------|
| currentValue | The number currently displayed |
| previousValue | The first number in the operation |
| operation | The selected operation (+, -, *, /) |
| shouldResetDisplay | Flag to reset display on next input |

## Step 5: Test the Application

1. Open `index.html` in your web browser
2. Test these operations:
   - Click 5 + 3 = → Result: 8
   - Click 12 * 4 = → Result: 48
   - Click 20 / 4 = → Result: 5
   - Verify the C button clears all values

## Step 6: Add to Website Documentation

To make this example appear in the JMiniApp documentation, update `website/docs/sidebar.ts`:

Find the examples section and add:

```typescript
{
    text: 'Calculator',
    link: '/docs/examples/calculator'
}
```

Complete entry should look like:

```typescript
{
    text: 'Examples',
    items: [
        {
            text: 'Counter',
            link: '/docs/examples/counter'
        },
        {
            text: 'Calculator',
            link: '/docs/examples/calculator'
        }
    ]
}
```

## Implementation Checklist

-  Created `examples/calculator/` directory (on your PC)
-  Implemented `index.html` with responsive grid layout
-  Implemented `index.js` with calculator logic
-  Created `README.md` with running instructions
-  Created `website/docs/examples/calculator.md` tutorial
-  Updated `website/docs/sidebar.ts` with new example link

## How to Run Your Example

Once everything is set up locally:

```bash
# From your PC local directory
cd your-pc/jminiapp-project/jminiapp/examples/calculator

# Open in browser
# Windows: start index.html
# macOS: open index.html
# Linux: xdg-open index.html
```

Or use a local server:

```bash
# If you have Python 3 installed:
python -m http.server 8000
# Then visit: http://localhost:8000
```

## Next Steps

- Modify the styling to create your own theme
- Add keyboard support for number input
- Implement scientific calculator functions
- Add calculation history

## Author

AXLAAF - https://github.com/AXLAAF

For more information about JMiniApp, visit the official repository: https://github.com/luisburgos/jminiapp

---

## PASO 8: Modify `sidebar.ts` (on your pc PC)

**Ruta:** `website/docs/sidebar.ts`

Find the examples section and add your new application:

```typescript
// Busca algo similar a esto:
{
    text: 'Examples',
    items: [
        {
            text: 'Counter',
            link: '/docs/examples/counter'
        },
        // AÑADE ESTO ABAJO:
        {
            text: 'Calculator',
            link: '/docs/examples/calculator'
        }
    ]
}
```
