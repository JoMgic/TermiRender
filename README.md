# TermiRender
A small Terminal-Ascii-Art 3D visualizer.


<!doctype html>
<html lang="de">
<head>
  <meta charset="utf-8">
  <title>Video‑Demo aus dem Root‑Folder</title>

  <style>
    /* Optional – responsives Layout, damit das Video nie über den Bildschirm hinausragt */
    .responsive-video {
      position: relative;
      padding‑bottom: 56.25%;   /* 16:9‑Verhältnis */
      height: 0;
      overflow: hidden;
    }
    .responsive-video video {
      position: absolute;
      top: 0; left: 0;
      width: 100%;
      height: 100%;
    }
  </style>
</head>

<body>
  <h2>Horizontal‑Video</h2>
  <div class="responsive-video">
    <video controls preload="metadata" poster="horizontal-poster.jpg">
      <!-- weil die Datei im **Root** liegt, reicht nur der Dateiname -->
      <source src="horizontal.mp4" type="video/mp4">
      Dein Browser unterstützt das MP4‑Format nicht.
    </video>
  </div>

  <h2>Vertikal‑Video</h2>
  <div class="responsive-video">
    <video controls preload="metadata" poster="vertikal-poster.jpg">
      <source src="vertikal.mp4" type="video/mp4">
      Dein Browser unterstützt das MP4‑Format nicht.
    </video>
  </div>
</body>
</html>


Future Improvements:
- scalable size

3D Models made by OpenAIs ChatGPT
