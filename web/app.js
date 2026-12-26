import * as THREE from "https://cdn.jsdelivr.net/npm/three@0.170.0/build/three.module.js";

const scene = new THREE.Scene();
scene.background = new THREE.Color("#ddd");

function makeView(x, y, z, upY = 1) {
  const camera = new THREE.OrthographicCamera(-3, 3, 3, -3, 0.1, 100);
  camera.position.set(x, y, z);
  camera.up.set(0, upY, 0);
  camera.lookAt(0, 0, 0);

  const renderer = new THREE.WebGLRenderer({ antialias: true });
  renderer.setSize(300, 300);
  document.body.appendChild(renderer.domElement);

  return () => renderer.render(scene, camera);
}

const views = [makeView(5, 5, 5), makeView(-5, -5, -5, -1)];

const box = new THREE.BoxGeometry(0.95, 0.95, 0.95);
const edges = new THREE.EdgesGeometry(box);
const black = new THREE.LineBasicMaterial({ color: "black" });

const paint = color => new THREE.MeshBasicMaterial({ color });
const inside = paint("#222");
const white = paint("white");
const yellow = paint("yellow");
const green = paint("green");
const blue = paint("blue");
const red = paint("red");
const orange = paint("orange");

async function buildCube() {
  const res = await fetch("/api/build");
  if (!res.ok) throw new Error(`Request failed: ${res.status}`);

  scene.clear();
  for (const item of (await res.text()).split(";")) {
    const [d, r, c] = item.split(",").map(Number);

    // order: right, left, top, bottom, front, back
    const faces = [
      c === 3 ? orange : inside, // right
      c === 1 ? red    : inside, // left
      d === 1 ? white  : inside, // top
      d === 3 ? yellow : inside, // bottom
      r === 1 ? blue   : inside, // front
      r === 3 ? green  : inside, // back
    ];

    const cubie = new THREE.Mesh(box, faces);
    cubie.add(new THREE.LineSegments(edges, black));
    cubie.position.set(c - 2, 2 - d, 2 - r); // x, y, z
    scene.add(cubie); 
  }
  views.forEach(draw => draw());
}

document.getElementById("build").addEventListener("click", buildCube);