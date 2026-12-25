const user = {
  name: "itSekhar",
};

function intro() {
  console.log(this);
}

intro.call(user);
intro.apply(user);
intro.bind(user);
