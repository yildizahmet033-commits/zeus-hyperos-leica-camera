v2.3 on top of v2.2 (comments in the scripts are Turkish):

- video-zoom-10x.py: rear video zoom limit 6x -> 10x (slow motion and front camera unchanged). Idea from acerhizmq's cupid camera hooks.
- movie-effects.py: enable Magic zoom, Slow shutter, Night time-lapse and Parallel world in the Zeus device class (Time freeze stays off).
- dollyzoom-1088.py: libDollyZoom copies NV12 frames using the encoder's 1088 line slice height (fixes the green edge in Magic zoom).
- Night time-lapse: capture interval 10000 ms -> 240 ms in the effect's smali (classes13, D.smali).
