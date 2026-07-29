function add(a, b) {
  return a + b;
}

function subtract(a, b) {
  return a - b;
}

function multiply(a, b) {
  return a * b;
}

module.exports = { add, subtract, multiply };

if (require.main === module) {
  console.log("Node.js App — Harness CI Looping Strategy Tidbit");
  console.log(`add(2, 3) = ${add(2, 3)}`);
  console.log(`subtract(5, 2) = ${subtract(5, 2)}`);
  console.log(`multiply(4, 3) = ${multiply(4, 3)}`);
}
