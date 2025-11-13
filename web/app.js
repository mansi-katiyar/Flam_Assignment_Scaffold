// Minimal compiled JS from TypeScript (included for demo)
var fpsEl = document.getElementById('fps');
var last = performance.now();
function fakeLoop() {
    var now = performance.now();
    var fps = Math.round(1000 / (now - last));
    fpsEl.innerText = String(fps);
    last = now;
    requestAnimationFrame(fakeLoop);
}
fakeLoop();