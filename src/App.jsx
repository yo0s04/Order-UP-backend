import { useState } from "react";

import Title from "./Title";
import Game from "./Game";

import staff1Img from './assets/itiran.png'
import staff2Img from './assets/mac.png'
import staff3Img from './assets/saize.png'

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