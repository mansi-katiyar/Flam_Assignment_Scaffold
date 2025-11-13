// Minimal TypeScript viewer (compile with tsc to produce app.js)
let fpsEl = document.getElementById('fps')!;
let last = performance.now();
function fakeLoop() {
  const now = performance.now();
  const fps = Math.round(1000 / (now - last));
  (fpsEl as HTMLElement).innerText = String(fps);
  last = now;
  requestAnimationFrame(fakeLoop);
}
fakeLoop();
