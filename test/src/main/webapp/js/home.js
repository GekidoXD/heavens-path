/* ==========================================================================
   Heaven's Path — home.js
   Injects a full-screen Three.js scene into .hero:
   a geodesic "Dyson shell" around a glowing core, armillary rings,
   drifting golden mist, tiny orbiting celestial bodies, and a starfield.
   Requires three.js (r128) to be loaded before this script.
   ========================================================================== */

(function () {
  var hero = document.querySelector('.hero');
  if (!hero) return;

  if (typeof THREE === 'undefined') {
    console.error('Heaven\'s Path: three.js must be loaded before home.js');
    return;
  }

  var canvas = document.createElement('canvas');
  canvas.className = 'bg-canvas';
  hero.insertBefore(canvas, hero.firstChild);

  var scene = new THREE.Scene();
  var camera = new THREE.PerspectiveCamera(50, hero.clientWidth / hero.clientHeight, 0.1, 100);
  camera.position.z = 7;

  var renderer = new THREE.WebGLRenderer({ canvas: canvas, alpha: true, antialias: true });
  renderer.setPixelRatio(Math.min(window.devicePixelRatio || 1, 2));
  renderer.setSize(hero.clientWidth, hero.clientHeight);

  // ---------- Palette ----------
  var GOLD = 0xc9a24a;
  var GOLD_BRIGHT = 0xe8c876;
  var JADE = 0x2f6b52;

  // ---------- Core glow (the star inside the shell) ----------
  function makeGlowTexture() {
    var size = 256;
    var c = document.createElement('canvas');
    c.width = c.height = size;
    var ctx = c.getContext('2d');
    var grad = ctx.createRadialGradient(size / 2, size / 2, 0, size / 2, size / 2, size / 2);
    grad.addColorStop(0, 'rgba(255, 245, 220, 1)');
    grad.addColorStop(0.25, 'rgba(232, 200, 118, 0.9)');
    grad.addColorStop(0.6, 'rgba(201, 162, 74, 0.25)');
    grad.addColorStop(1, 'rgba(201, 162, 74, 0)');
    ctx.fillStyle = grad;
    ctx.fillRect(0, 0, size, size);
    return new THREE.CanvasTexture(c);
  }

  var glowMaterial = new THREE.SpriteMaterial({
    map: makeGlowTexture(),
    blending: THREE.AdditiveBlending,
    depthWrite: false,
    transparent: true
  });
  var glowSprite = new THREE.Sprite(glowMaterial);
  glowSprite.scale.set(2.6, 2.6, 1);
  scene.add(glowSprite);

  var coreGeo = new THREE.SphereGeometry(0.12, 16, 16);
  var coreMat = new THREE.MeshBasicMaterial({ color: 0xfff3d6 });
  var core = new THREE.Mesh(coreGeo, coreMat);
  scene.add(core);

  // ---------- Geodesic shells (the Dyson structure) ----------
  function makeShell(radius, detail, color, opacity) {
    var geo = new THREE.IcosahedronGeometry(radius, detail);
    var wireGeo = new THREE.WireframeGeometry(geo);
    var mat = new THREE.LineBasicMaterial({ color: color, transparent: true, opacity: opacity });
    return new THREE.LineSegments(wireGeo, mat);
  }

  var shellInner = makeShell(2.0, 1, GOLD, 0.55);
  var shellOuter = makeShell(2.9, 1, GOLD_BRIGHT, 0.22);
  scene.add(shellInner);
  scene.add(shellOuter);

  // ---------- Orbiting rings (armillary) ----------
  var rings = [];
  var ringConfigs = [
    { radius: 3.4, tube: 0.008, color: GOLD_BRIGHT, tiltX: 1.1, tiltZ: 0.3, speed: 0.06 },
    { radius: 3.9, tube: 0.006, color: JADE, tiltX: 0.4, tiltZ: 1.4, speed: -0.04 },
    { radius: 4.4, tube: 0.005, color: GOLD, tiltX: 1.9, tiltZ: 0.8, speed: 0.03 }
  ];
  ringConfigs.forEach(function (cfg) {
    var geo = new THREE.TorusGeometry(cfg.radius, cfg.tube, 8, 128);
    var mat = new THREE.MeshBasicMaterial({ color: cfg.color, transparent: true, opacity: 0.5 });
    var ring = new THREE.Mesh(geo, mat);
    ring.rotation.x = cfg.tiltX;
    ring.rotation.z = cfg.tiltZ;
    ring.userData.speed = cfg.speed;
    scene.add(ring);
    rings.push(ring);
  });

  // ---------- Starfield ----------
  var starCount = 800;
  var starGeo = new THREE.BufferGeometry();
  var starPositions = new Float32Array(starCount * 3);
  for (var i = 0; i < starCount; i++) {
    var sRadius = 15 + Math.random() * 25;
    var sTheta = Math.random() * Math.PI * 2;
    var sPhi = Math.acos(2 * Math.random() - 1);
    starPositions[i * 3] = sRadius * Math.sin(sPhi) * Math.cos(sTheta);
    starPositions[i * 3 + 1] = sRadius * Math.sin(sPhi) * Math.sin(sTheta);
    starPositions[i * 3 + 2] = sRadius * Math.cos(sPhi);
  }
  starGeo.setAttribute('position', new THREE.BufferAttribute(starPositions, 3));
  var starMat = new THREE.PointsMaterial({ color: 0xe9e3d3, size: 0.05, transparent: true, opacity: 0.6 });
  var stars = new THREE.Points(starGeo, starMat);
  scene.add(stars);

  // ---------- Golden mist ----------
  var mistCount = 140;
  var mistGeo = new THREE.BufferGeometry();
  var mistPositions = new Float32Array(mistCount * 3);
  var mistBase = [];
  for (var m = 0; m < mistCount; m++) {
    mistBase.push({
      radius: 2.6 + Math.random() * 3.2,
      theta: Math.random() * Math.PI * 2,
      phi: Math.acos((Math.random() * 2) - 1),
      speed: 0.03 + Math.random() * 0.05,
      wobbleSpeed: 0.15 + Math.random() * 0.25,
      phase: Math.random() * Math.PI * 2
    });
  }
  mistGeo.setAttribute('position', new THREE.BufferAttribute(mistPositions, 3));

  function makeMistTexture() {
    var size = 128;
    var c = document.createElement('canvas');
    c.width = c.height = size;
    var ctx = c.getContext('2d');
    var grad = ctx.createRadialGradient(size / 2, size / 2, 0, size / 2, size / 2, size / 2);
    grad.addColorStop(0, 'rgba(255, 240, 205, 1)');
    grad.addColorStop(0.4, 'rgba(232, 200, 118, 0.7)');
    grad.addColorStop(0.75, 'rgba(201, 162, 74, 0.15)');
    grad.addColorStop(1, 'rgba(201, 162, 74, 0)');
    ctx.fillStyle = grad;
    ctx.fillRect(0, 0, size, size);
    return new THREE.CanvasTexture(c);
  }

  var mistMat = new THREE.PointsMaterial({
    map: makeMistTexture(),
    color: 0xd9b673,
    size: 0.35,
    transparent: true,
    opacity: 0.55,
    blending: THREE.AdditiveBlending,
    depthWrite: false,
    sizeAttenuation: true
  });
  var mist = new THREE.Points(mistGeo, mistMat);
  scene.add(mist);

  function updateMist(t) {
    var pos = mist.geometry.attributes.position.array;
    for (var i = 0; i < mistCount; i++) {
      var b = mistBase[i];
      var theta = b.theta + t * b.speed;
      var wobble = Math.sin(t * b.wobbleSpeed + b.phase) * 0.4;
      var r = b.radius + wobble;
      pos[i * 3] = r * Math.sin(b.phi) * Math.cos(theta);
      pos[i * 3 + 1] = r * Math.sin(b.phi) * Math.sin(theta) + Math.sin(t * 0.2 + b.phase) * 0.3;
      pos[i * 3 + 2] = r * Math.cos(b.phi);
    }
    mist.geometry.attributes.position.needsUpdate = true;
  }

  // ---------- Tiny celestial bodies ----------
  var celestialConfigs = [
    { radius: 9, size: 0.16, color: 0xdccab0, incline: 0.3, speed: 0.015, ring: false },
    { radius: 11, size: 0.11, color: 0x6f8f7c, incline: 1.1, speed: -0.010, ring: false },
    { radius: 13, size: 0.20, color: 0xb98a5e, incline: 0.7, speed: 0.008, ring: true },
    { radius: 10, size: 0.08, color: 0xe9e3d3, incline: -0.6, speed: -0.018, ring: false },
    { radius: 14.5, size: 0.14, color: 0x8fa5c9, incline: 1.6, speed: 0.006, ring: false }
  ];
  var celestialPivots = [];
  celestialConfigs.forEach(function (cfg) {
    var pivot = new THREE.Object3D();
    pivot.rotation.x = cfg.incline;
    pivot.rotation.z = Math.random() * Math.PI;

    var bodyGeo = new THREE.SphereGeometry(cfg.size, 16, 16);
    var bodyMat = new THREE.MeshBasicMaterial({ color: cfg.color });
    var body = new THREE.Mesh(bodyGeo, bodyMat);
    body.position.set(cfg.radius, 0, 0);
    pivot.add(body);

    if (cfg.ring) {
      var ringGeo = new THREE.TorusGeometry(cfg.size * 1.8, cfg.size * 0.06, 8, 48);
      var ringMat = new THREE.MeshBasicMaterial({ color: cfg.color, transparent: true, opacity: 0.5 });
      var ringMesh = new THREE.Mesh(ringGeo, ringMat);
      ringMesh.rotation.x = Math.PI / 2.3;
      body.add(ringMesh);
    }

    pivot.userData.speed = cfg.speed;
    scene.add(pivot);
    celestialPivots.push(pivot);
  });

  // ---------- Mouse parallax ----------
  var targetRotX = 0, targetRotY = 0;
  var currentRotX = 0, currentRotY = 0;

  hero.addEventListener('mousemove', function (e) {
    var rect = hero.getBoundingClientRect();
    var nx = ((e.clientX - rect.left) / rect.width) * 2 - 1;
    var ny = ((e.clientY - rect.top) / rect.height) * 2 - 1;
    targetRotY = nx * 0.35;
    targetRotX = ny * 0.25;
  });

  hero.addEventListener('touchmove', function (e) {
    if (e.touches.length > 0) {
      var rect = hero.getBoundingClientRect();
      var nx = ((e.touches[0].clientX - rect.left) / rect.width) * 2 - 1;
      var ny = ((e.touches[0].clientY - rect.top) / rect.height) * 2 - 1;
      targetRotY = nx * 0.35;
      targetRotX = ny * 0.25;
    }
  }, { passive: true });

  function resize() {
    camera.aspect = hero.clientWidth / hero.clientHeight;
    camera.updateProjectionMatrix();
    renderer.setSize(hero.clientWidth, hero.clientHeight);
  }
  window.addEventListener('resize', resize);

  var clock = new THREE.Clock();
  function animate() {
    var t = clock.getElapsedTime();

    shellInner.rotation.y = t * 0.05;
    shellInner.rotation.x = t * 0.02;
    shellOuter.rotation.y = -t * 0.03;
    shellOuter.rotation.x = t * 0.015;

    rings.forEach(function (ring) {
      ring.rotation.z += ring.userData.speed * 0.01;
    });

    var pulse = 1 + Math.sin(t * 1.2) * 0.08;
    glowSprite.scale.set(2.6 * pulse, 2.6 * pulse, 1);

    stars.rotation.y = t * 0.005;

    updateMist(t);
    celestialPivots.forEach(function (pivot) {
      pivot.rotation.y += pivot.userData.speed * 0.01;
    });

    currentRotX += (targetRotX - currentRotX) * 0.04;
    currentRotY += (targetRotY - currentRotY) * 0.04;
    camera.position.x = Math.sin(currentRotY) * 7;
    camera.position.z = Math.cos(currentRotY) * 7 * Math.cos(currentRotX);
    camera.position.y = Math.sin(currentRotX) * 3;
    camera.lookAt(0, 0, 0);

    renderer.render(scene, camera);
    requestAnimationFrame(animate);
  }
  animate();
})();