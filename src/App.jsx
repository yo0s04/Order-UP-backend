import { useState } from "react";

import Title from "./Title";
import Game from "./Game";

export default function App() {

  const [page, setPage] = useState("title");

  return (
    <>
      {page === "title" && (
        <Title
          onStart={() => setPage("game")}
        />
      )}

      {page === "game" && (
        <Game />
      )}
    </>
  );
}