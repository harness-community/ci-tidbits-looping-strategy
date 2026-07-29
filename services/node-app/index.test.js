const { add, subtract, multiply } = require("./index");

test("add(2, 3) should equal 5", () => {
  expect(add(2, 3)).toBe(5);
});

test("subtract(5, 2) should equal 3", () => {
  expect(subtract(5, 2)).toBe(3);
});

test("multiply(4, 3) should equal 12", () => {
  expect(multiply(4, 3)).toBe(12);
});
