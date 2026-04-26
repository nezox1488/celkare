package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/EXTEfx.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTEfx {

    // ========== ПОЛЯ ==========
    public static final int ALC_EFX_MAJOR_VERSION = 131073;
    public static final int ALC_EFX_MINOR_VERSION = 131074;
    public static final int ALC_MAX_AUXILIARY_SENDS = 131075;
    public static final int AL_METERS_PER_UNIT = 131076;
    public static final int AL_DIRECT_FILTER = 131077;
    public static final int AL_AUXILIARY_SEND_FILTER = 131078;
    public static final int AL_AIR_ABSORPTION_FACTOR = 131079;
    public static final int AL_ROOM_ROLLOFF_FACTOR = 131080;
    public static final int AL_CONE_OUTER_GAINHF = 131081;
    public static final int AL_DIRECT_FILTER_GAINHF_AUTO = 131082;
    public static final int AL_AUXILIARY_SEND_FILTER_GAIN_AUTO = 131083;
    public static final int AL_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 131084;
    public static final int AL_EFFECTSLOT_NULL = 0;
    public static final int AL_EFFECTSLOT_EFFECT = 1;
    public static final int AL_EFFECTSLOT_GAIN = 2;
    public static final int AL_EFFECTSLOT_AUXILIARY_SEND_AUTO = 3;
    public static final int AL_REVERB_DENSITY = 1;
    public static final int AL_REVERB_DIFFUSION = 2;
    public static final int AL_REVERB_GAIN = 3;
    public static final int AL_REVERB_GAINHF = 4;
    public static final int AL_REVERB_DECAY_TIME = 5;
    public static final int AL_REVERB_DECAY_HFRATIO = 6;
    public static final int AL_REVERB_REFLECTIONS_GAIN = 7;
    public static final int AL_REVERB_REFLECTIONS_DELAY = 8;
    public static final int AL_REVERB_LATE_REVERB_GAIN = 9;
    public static final int AL_REVERB_LATE_REVERB_DELAY = 10;
    public static final int AL_REVERB_AIR_ABSORPTION_GAINHF = 11;
    public static final int AL_REVERB_ROOM_ROLLOFF_FACTOR = 12;
    public static final int AL_REVERB_DECAY_HFLIMIT = 13;
    public static final int AL_EAXREVERB_DENSITY = 1;
    public static final int AL_EAXREVERB_DIFFUSION = 2;
    public static final int AL_EAXREVERB_GAIN = 3;
    public static final int AL_EAXREVERB_GAINHF = 4;
    public static final int AL_EAXREVERB_GAINLF = 5;
    public static final int AL_EAXREVERB_DECAY_TIME = 6;
    public static final int AL_EAXREVERB_DECAY_HFRATIO = 7;
    public static final int AL_EAXREVERB_DECAY_LFRATIO = 8;
    public static final int AL_EAXREVERB_REFLECTIONS_GAIN = 9;
    public static final int AL_EAXREVERB_REFLECTIONS_DELAY = 10;
    public static final int AL_EAXREVERB_REFLECTIONS_PAN = 11;
    public static final int AL_EAXREVERB_LATE_REVERB_GAIN = 12;
    public static final int AL_EAXREVERB_LATE_REVERB_DELAY = 13;
    public static final int AL_EAXREVERB_LATE_REVERB_PAN = 14;
    public static final int AL_EAXREVERB_ECHO_TIME = 15;
    public static final int AL_EAXREVERB_ECHO_DEPTH = 16;
    public static final int AL_EAXREVERB_MODULATION_TIME = 17;
    public static final int AL_EAXREVERB_MODULATION_DEPTH = 18;
    public static final int AL_EAXREVERB_AIR_ABSORPTION_GAINHF = 19;
    public static final int AL_EAXREVERB_HFREFERENCE = 20;
    public static final int AL_EAXREVERB_LFREFERENCE = 21;
    public static final int AL_EAXREVERB_ROOM_ROLLOFF_FACTOR = 22;
    public static final int AL_EAXREVERB_DECAY_HFLIMIT = 23;
    public static final int AL_CHORUS_WAVEFORM = 1;
    public static final int AL_CHORUS_PHASE = 2;
    public static final int AL_CHORUS_RATE = 3;
    public static final int AL_CHORUS_DEPTH = 4;
    public static final int AL_CHORUS_FEEDBACK = 5;
    public static final int AL_CHORUS_DELAY = 6;
    public static final int AL_DISTORTION_EDGE = 1;
    public static final int AL_DISTORTION_GAIN = 2;
    public static final int AL_DISTORTION_LOWPASS_CUTOFF = 3;
    public static final int AL_DISTORTION_EQCENTER = 4;
    public static final int AL_DISTORTION_EQBANDWIDTH = 5;
    public static final int AL_ECHO_DELAY = 1;
    public static final int AL_ECHO_LRDELAY = 2;
    public static final int AL_ECHO_DAMPING = 3;
    public static final int AL_ECHO_FEEDBACK = 4;
    public static final int AL_ECHO_SPREAD = 5;
    public static final int AL_FLANGER_WAVEFORM = 1;
    public static final int AL_FLANGER_PHASE = 2;
    public static final int AL_FLANGER_RATE = 3;
    public static final int AL_FLANGER_DEPTH = 4;
    public static final int AL_FLANGER_FEEDBACK = 5;
    public static final int AL_FLANGER_DELAY = 6;
    public static final int AL_FREQUENCY_SHIFTER_FREQUENCY = 1;
    public static final int AL_FREQUENCY_SHIFTER_LEFT_DIRECTION = 2;
    public static final int AL_FREQUENCY_SHIFTER_RIGHT_DIRECTION = 3;
    public static final int AL_VOCMORPHER_PHONEMEA = 1;
    public static final int AL_VOCMORPHER_PHONEMEA_COARSE_TUNING = 2;
    public static final int AL_VOCMORPHER_PHONEMEB = 3;
    public static final int AL_VOCMORPHER_PHONEMEB_COARSE_TUNING = 4;
    public static final int AL_VOCMORPHER_WAVEFORM = 5;
    public static final int AL_VOCMORPHER_RATE = 6;
    public static final int AL_PITCH_SHIFTER_COARSE_TUNE = 1;
    public static final int AL_PITCH_SHIFTER_FINE_TUNE = 2;
    public static final int AL_RING_MODULATOR_FREQUENCY = 1;
    public static final int AL_RING_MODULATOR_HIGHPASS_CUTOFF = 2;
    public static final int AL_RING_MODULATOR_WAVEFORM = 3;
    public static final int AL_AUTOWAH_ATTACK_TIME = 1;
    public static final int AL_AUTOWAH_RELEASE_TIME = 2;
    public static final int AL_AUTOWAH_RESONANCE = 3;
    public static final int AL_AUTOWAH_PEAK_GAIN = 4;
    public static final int AL_COMPRESSOR_ONOFF = 1;
    public static final int AL_EQUALIZER_LOW_GAIN = 1;
    public static final int AL_EQUALIZER_LOW_CUTOFF = 2;
    public static final int AL_EQUALIZER_MID1_GAIN = 3;
    public static final int AL_EQUALIZER_MID1_CENTER = 4;
    public static final int AL_EQUALIZER_MID1_WIDTH = 5;
    public static final int AL_EQUALIZER_MID2_GAIN = 6;
    public static final int AL_EQUALIZER_MID2_CENTER = 7;
    public static final int AL_EQUALIZER_MID2_WIDTH = 8;
    public static final int AL_EQUALIZER_HIGH_GAIN = 9;
    public static final int AL_EQUALIZER_HIGH_CUTOFF = 10;
    public static final int AL_EFFECT_FIRST_PARAMETER = 0;
    public static final int AL_EFFECT_LAST_PARAMETER = 32768;
    public static final int AL_EFFECT_TYPE = 32769;
    public static final int AL_EFFECT_NULL = 0;
    public static final int AL_EFFECT_REVERB = 1;
    public static final int AL_EFFECT_CHORUS = 2;
    public static final int AL_EFFECT_DISTORTION = 3;
    public static final int AL_EFFECT_ECHO = 4;
    public static final int AL_EFFECT_FLANGER = 5;
    public static final int AL_EFFECT_FREQUENCY_SHIFTER = 6;
    public static final int AL_EFFECT_VOCAL_MORPHER = 7;
    public static final int AL_EFFECT_PITCH_SHIFTER = 8;
    public static final int AL_EFFECT_RING_MODULATOR = 9;
    public static final int AL_EFFECT_AUTOWAH = 10;
    public static final int AL_EFFECT_COMPRESSOR = 11;
    public static final int AL_EFFECT_EQUALIZER = 12;
    public static final int AL_EFFECT_EAXREVERB = 32768;
    public static final int AL_LOWPASS_GAIN = 1;
    public static final int AL_LOWPASS_GAINHF = 2;
    public static final int AL_HIGHPASS_GAIN = 1;
    public static final int AL_HIGHPASS_GAINLF = 2;
    public static final int AL_BANDPASS_GAIN = 1;
    public static final int AL_BANDPASS_GAINLF = 2;
    public static final int AL_BANDPASS_GAINHF = 3;
    public static final int AL_FILTER_FIRST_PARAMETER = 0;
    public static final int AL_FILTER_LAST_PARAMETER = 32768;
    public static final int AL_FILTER_TYPE = 32769;
    public static final int AL_FILTER_NULL = 0;
    public static final int AL_FILTER_LOWPASS = 1;
    public static final int AL_FILTER_HIGHPASS = 2;
    public static final int AL_FILTER_BANDPASS = 3;
    public static final float AL_MIN_AIR_ABSORPTION_FACTOR = 0.0;
    public static final float AL_MAX_AIR_ABSORPTION_FACTOR = 10.0;
    public static final float AL_DEFAULT_AIR_ABSORPTION_FACTOR = 0.0;
    public static final float AL_MIN_ROOM_ROLLOFF_FACTOR = 0.0;
    public static final float AL_MAX_ROOM_ROLLOFF_FACTOR = 10.0;
    public static final float AL_DEFAULT_ROOM_ROLLOFF_FACTOR = 0.0;
    public static final float AL_MIN_CONE_OUTER_GAINHF = 0.0;
    public static final float AL_MAX_CONE_OUTER_GAINHF = 1.0;
    public static final float AL_DEFAULT_CONE_OUTER_GAINHF = 1.0;
    public static final int AL_MIN_DIRECT_FILTER_GAINHF_AUTO = 0;
    public static final int AL_MAX_DIRECT_FILTER_GAINHF_AUTO = 1;
    public static final int AL_DEFAULT_DIRECT_FILTER_GAINHF_AUTO = 1;
    public static final int AL_MIN_AUXILIARY_SEND_FILTER_GAIN_AUTO = 0;
    public static final int AL_MAX_AUXILIARY_SEND_FILTER_GAIN_AUTO = 1;
    public static final int AL_DEFAULT_AUXILIARY_SEND_FILTER_GAIN_AUTO = 1;
    public static final int AL_MIN_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 0;
    public static final int AL_MAX_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 1;
    public static final int AL_DEFAULT_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 1;
    public static final float AL_MIN_METERS_PER_UNIT = 1.4E-45;
    public static final float AL_MAX_METERS_PER_UNIT = 3.4028235E38;
    public static final float AL_DEFAULT_METERS_PER_UNIT = 1.0;
    public static final float AL_REVERB_MIN_DENSITY = 0.0;
    public static final float AL_REVERB_MAX_DENSITY = 1.0;
    public static final float AL_REVERB_DEFAULT_DENSITY = 1.0;
    public static final float AL_REVERB_MIN_DIFFUSION = 0.0;
    public static final float AL_REVERB_MAX_DIFFUSION = 1.0;
    public static final float AL_REVERB_DEFAULT_DIFFUSION = 1.0;
    public static final float AL_REVERB_MIN_GAIN = 0.0;
    public static final float AL_REVERB_MAX_GAIN = 1.0;
    public static final float AL_REVERB_DEFAULT_GAIN = 0.32;
    public static final float AL_REVERB_MIN_GAINHF = 0.0;
    public static final float AL_REVERB_MAX_GAINHF = 1.0;
    public static final float AL_REVERB_DEFAULT_GAINHF = 0.89;
    public static final float AL_REVERB_MIN_DECAY_TIME = 0.1;
    public static final float AL_REVERB_MAX_DECAY_TIME = 20.0;
    public static final float AL_REVERB_DEFAULT_DECAY_TIME = 1.49;
    public static final float AL_REVERB_MIN_DECAY_HFRATIO = 0.1;
    public static final float AL_REVERB_MAX_DECAY_HFRATIO = 2.0;
    public static final float AL_REVERB_DEFAULT_DECAY_HFRATIO = 0.83;
    public static final float AL_REVERB_MIN_REFLECTIONS_GAIN = 0.0;
    public static final float AL_REVERB_MAX_REFLECTIONS_GAIN = 3.16;
    public static final float AL_REVERB_DEFAULT_REFLECTIONS_GAIN = 0.05;
    public static final float AL_REVERB_MIN_REFLECTIONS_DELAY = 0.0;
    public static final float AL_REVERB_MAX_REFLECTIONS_DELAY = 0.3;
    public static final float AL_REVERB_DEFAULT_REFLECTIONS_DELAY = 0.007;
    public static final float AL_REVERB_MIN_LATE_REVERB_GAIN = 0.0;
    public static final float AL_REVERB_MAX_LATE_REVERB_GAIN = 10.0;
    public static final float AL_REVERB_DEFAULT_LATE_REVERB_GAIN = 1.26;
    public static final float AL_REVERB_MIN_LATE_REVERB_DELAY = 0.0;
    public static final float AL_REVERB_MAX_LATE_REVERB_DELAY = 0.1;
    public static final float AL_REVERB_DEFAULT_LATE_REVERB_DELAY = 0.011;
    public static final float AL_REVERB_MIN_AIR_ABSORPTION_GAINHF = 0.892;
    public static final float AL_REVERB_MAX_AIR_ABSORPTION_GAINHF = 1.0;
    public static final float AL_REVERB_DEFAULT_AIR_ABSORPTION_GAINHF = 0.994;
    public static final float AL_REVERB_MIN_ROOM_ROLLOFF_FACTOR = 0.0;
    public static final float AL_REVERB_MAX_ROOM_ROLLOFF_FACTOR = 10.0;
    public static final float AL_REVERB_DEFAULT_ROOM_ROLLOFF_FACTOR = 0.0;
    public static final int AL_REVERB_MIN_DECAY_HFLIMIT = 0;
    public static final int AL_REVERB_MAX_DECAY_HFLIMIT = 1;
    public static final int AL_REVERB_DEFAULT_DECAY_HFLIMIT = 1;
    public static final float AL_EAXREVERB_MIN_DENSITY = 0.0;
    public static final float AL_EAXREVERB_MAX_DENSITY = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_DENSITY = 1.0;
    public static final float AL_EAXREVERB_MIN_DIFFUSION = 0.0;
    public static final float AL_EAXREVERB_MAX_DIFFUSION = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_DIFFUSION = 1.0;
    public static final float AL_EAXREVERB_MIN_GAIN = 0.0;
    public static final float AL_EAXREVERB_MAX_GAIN = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_GAIN = 0.32;
    public static final float AL_EAXREVERB_MIN_GAINHF = 0.0;
    public static final float AL_EAXREVERB_MAX_GAINHF = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_GAINHF = 0.89;
    public static final float AL_EAXREVERB_MIN_GAINLF = 0.0;
    public static final float AL_EAXREVERB_MAX_GAINLF = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_GAINLF = 1.0;
    public static final float AL_EAXREVERB_MIN_DECAY_TIME = 0.1;
    public static final float AL_EAXREVERB_MAX_DECAY_TIME = 20.0;
    public static final float AL_EAXREVERB_DEFAULT_DECAY_TIME = 1.49;
    public static final float AL_EAXREVERB_MIN_DECAY_HFRATIO = 0.1;
    public static final float AL_EAXREVERB_MAX_DECAY_HFRATIO = 2.0;
    public static final float AL_EAXREVERB_DEFAULT_DECAY_HFRATIO = 0.83;
    public static final float AL_EAXREVERB_MIN_DECAY_LFRATIO = 0.1;
    public static final float AL_EAXREVERB_MAX_DECAY_LFRATIO = 2.0;
    public static final float AL_EAXREVERB_DEFAULT_DECAY_LFRATIO = 1.0;
    public static final float AL_EAXREVERB_MIN_REFLECTIONS_GAIN = 0.0;
    public static final float AL_EAXREVERB_MAX_REFLECTIONS_GAIN = 3.16;
    public static final float AL_EAXREVERB_DEFAULT_REFLECTIONS_GAIN = 0.05;
    public static final float AL_EAXREVERB_MIN_REFLECTIONS_DELAY = 0.0;
    public static final float AL_EAXREVERB_MAX_REFLECTIONS_DELAY = 0.3;
    public static final float AL_EAXREVERB_DEFAULT_REFLECTIONS_DELAY = 0.007;
    public static final float AL_EAXREVERB_DEFAULT_REFLECTIONS_PAN_XYZ = 0.0;
    public static final float AL_EAXREVERB_MIN_LATE_REVERB_GAIN = 0.0;
    public static final float AL_EAXREVERB_MAX_LATE_REVERB_GAIN = 10.0;
    public static final float AL_EAXREVERB_DEFAULT_LATE_REVERB_GAIN = 1.26;
    public static final float AL_EAXREVERB_MIN_LATE_REVERB_DELAY = 0.0;
    public static final float AL_EAXREVERB_MAX_LATE_REVERB_DELAY = 0.1;
    public static final float AL_EAXREVERB_DEFAULT_LATE_REVERB_DELAY = 0.011;
    public static final float AL_EAXREVERB_DEFAULT_LATE_REVERB_PAN_XYZ = 0.0;
    public static final float AL_EAXREVERB_MIN_ECHO_TIME = 0.075;
    public static final float AL_EAXREVERB_MAX_ECHO_TIME = 0.25;
    public static final float AL_EAXREVERB_DEFAULT_ECHO_TIME = 0.25;
    public static final float AL_EAXREVERB_MIN_ECHO_DEPTH = 0.0;
    public static final float AL_EAXREVERB_MAX_ECHO_DEPTH = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_ECHO_DEPTH = 0.0;
    public static final float AL_EAXREVERB_MIN_MODULATION_TIME = 0.04;
    public static final float AL_EAXREVERB_MAX_MODULATION_TIME = 4.0;
    public static final float AL_EAXREVERB_DEFAULT_MODULATION_TIME = 0.25;
    public static final float AL_EAXREVERB_MIN_MODULATION_DEPTH = 0.0;
    public static final float AL_EAXREVERB_MAX_MODULATION_DEPTH = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_MODULATION_DEPTH = 0.0;
    public static final float AL_EAXREVERB_MIN_AIR_ABSORPTION_GAINHF = 0.892;
    public static final float AL_EAXREVERB_MAX_AIR_ABSORPTION_GAINHF = 1.0;
    public static final float AL_EAXREVERB_DEFAULT_AIR_ABSORPTION_GAINHF = 0.994;
    public static final float AL_EAXREVERB_MIN_HFREFERENCE = 1000.0;
    public static final float AL_EAXREVERB_MAX_HFREFERENCE = 20000.0;
    public static final float AL_EAXREVERB_DEFAULT_HFREFERENCE = 5000.0;
    public static final float AL_EAXREVERB_MIN_LFREFERENCE = 20.0;
    public static final float AL_EAXREVERB_MAX_LFREFERENCE = 1000.0;
    public static final float AL_EAXREVERB_DEFAULT_LFREFERENCE = 250.0;
    public static final float AL_EAXREVERB_MIN_ROOM_ROLLOFF_FACTOR = 0.0;
    public static final float AL_EAXREVERB_MAX_ROOM_ROLLOFF_FACTOR = 10.0;
    public static final float AL_EAXREVERB_DEFAULT_ROOM_ROLLOFF_FACTOR = 0.0;
    public static final int AL_EAXREVERB_MIN_DECAY_HFLIMIT = 0;
    public static final int AL_EAXREVERB_MAX_DECAY_HFLIMIT = 1;
    public static final int AL_EAXREVERB_DEFAULT_DECAY_HFLIMIT = 1;
    public static final int AL_CHORUS_WAVEFORM_SINUSOID = 0;
    public static final int AL_CHORUS_WAVEFORM_TRIANGLE = 1;
    public static final int AL_CHORUS_MIN_WAVEFORM = 0;
    public static final int AL_CHORUS_MAX_WAVEFORM = 1;
    public static final int AL_CHORUS_DEFAULT_WAVEFORM = 1;
    public static final int AL_CHORUS_MIN_PHASE = -180;
    public static final int AL_CHORUS_MAX_PHASE = 180;
    public static final int AL_CHORUS_DEFAULT_PHASE = 90;
    public static final float AL_CHORUS_MIN_RATE = 0.0;
    public static final float AL_CHORUS_MAX_RATE = 10.0;
    public static final float AL_CHORUS_DEFAULT_RATE = 1.1;
    public static final float AL_CHORUS_MIN_DEPTH = 0.0;
    public static final float AL_CHORUS_MAX_DEPTH = 1.0;
    public static final float AL_CHORUS_DEFAULT_DEPTH = 0.1;
    public static final float AL_CHORUS_MIN_FEEDBACK = -1.0;
    public static final float AL_CHORUS_MAX_FEEDBACK = 1.0;
    public static final float AL_CHORUS_DEFAULT_FEEDBACK = 0.25;
    public static final float AL_CHORUS_MIN_DELAY = 0.0;
    public static final float AL_CHORUS_MAX_DELAY = 0.016;
    public static final float AL_CHORUS_DEFAULT_DELAY = 0.016;
    public static final float AL_DISTORTION_MIN_EDGE = 0.0;
    public static final float AL_DISTORTION_MAX_EDGE = 1.0;
    public static final float AL_DISTORTION_DEFAULT_EDGE = 0.2;
    public static final float AL_DISTORTION_MIN_GAIN = 0.01;
    public static final float AL_DISTORTION_MAX_GAIN = 1.0;
    public static final float AL_DISTORTION_DEFAULT_GAIN = 0.05;
    public static final float AL_DISTORTION_MIN_LOWPASS_CUTOFF = 80.0;
    public static final float AL_DISTORTION_MAX_LOWPASS_CUTOFF = 24000.0;
    public static final float AL_DISTORTION_DEFAULT_LOWPASS_CUTOFF = 8000.0;
    public static final float AL_DISTORTION_MIN_EQCENTER = 80.0;
    public static final float AL_DISTORTION_MAX_EQCENTER = 24000.0;
    public static final float AL_DISTORTION_DEFAULT_EQCENTER = 3600.0;
    public static final float AL_DISTORTION_MIN_EQBANDWIDTH = 80.0;
    public static final float AL_DISTORTION_MAX_EQBANDWIDTH = 24000.0;
    public static final float AL_DISTORTION_DEFAULT_EQBANDWIDTH = 3600.0;
    public static final float AL_ECHO_MIN_DELAY = 0.0;
    public static final float AL_ECHO_MAX_DELAY = 0.207;
    public static final float AL_ECHO_DEFAULT_DELAY = 0.1;
    public static final float AL_ECHO_MIN_LRDELAY = 0.0;
    public static final float AL_ECHO_MAX_LRDELAY = 0.404;
    public static final float AL_ECHO_DEFAULT_LRDELAY = 0.1;
    public static final float AL_ECHO_MIN_DAMPING = 0.0;
    public static final float AL_ECHO_MAX_DAMPING = 0.99;
    public static final float AL_ECHO_DEFAULT_DAMPING = 0.5;
    public static final float AL_ECHO_MIN_FEEDBACK = 0.0;
    public static final float AL_ECHO_MAX_FEEDBACK = 1.0;
    public static final float AL_ECHO_DEFAULT_FEEDBACK = 0.5;
    public static final float AL_ECHO_MIN_SPREAD = -1.0;
    public static final float AL_ECHO_MAX_SPREAD = 1.0;
    public static final float AL_ECHO_DEFAULT_SPREAD = -1.0;
    public static final int AL_FLANGER_WAVEFORM_SINUSOID = 0;
    public static final int AL_FLANGER_WAVEFORM_TRIANGLE = 1;
    public static final int AL_FLANGER_MIN_WAVEFORM = 0;
    public static final int AL_FLANGER_MAX_WAVEFORM = 1;
    public static final int AL_FLANGER_DEFAULT_WAVEFORM = 1;
    public static final int AL_FLANGER_MIN_PHASE = -180;
    public static final int AL_FLANGER_MAX_PHASE = 180;
    public static final int AL_FLANGER_DEFAULT_PHASE = 0;
    public static final float AL_FLANGER_MIN_RATE = 0.0;
    public static final float AL_FLANGER_MAX_RATE = 10.0;
    public static final float AL_FLANGER_DEFAULT_RATE = 0.27;
    public static final float AL_FLANGER_MIN_DEPTH = 0.0;
    public static final float AL_FLANGER_MAX_DEPTH = 1.0;
    public static final float AL_FLANGER_DEFAULT_DEPTH = 1.0;
    public static final float AL_FLANGER_MIN_FEEDBACK = -1.0;
    public static final float AL_FLANGER_MAX_FEEDBACK = 1.0;
    public static final float AL_FLANGER_DEFAULT_FEEDBACK = -0.5;
    public static final float AL_FLANGER_MIN_DELAY = 0.0;
    public static final float AL_FLANGER_MAX_DELAY = 0.004;
    public static final float AL_FLANGER_DEFAULT_DELAY = 0.002;
    public static final float AL_FREQUENCY_SHIFTER_MIN_FREQUENCY = 0.0;
    public static final float AL_FREQUENCY_SHIFTER_MAX_FREQUENCY = 24000.0;
    public static final float AL_FREQUENCY_SHIFTER_DEFAULT_FREQUENCY = 0.0;
    public static final int AL_FREQUENCY_SHIFTER_MIN_LEFT_DIRECTION = 0;
    public static final int AL_FREQUENCY_SHIFTER_MAX_LEFT_DIRECTION = 2;
    public static final int AL_FREQUENCY_SHIFTER_DEFAULT_LEFT_DIRECTION = 0;
    public static final int AL_FREQUENCY_SHIFTER_DIRECTION_DOWN = 0;
    public static final int AL_FREQUENCY_SHIFTER_DIRECTION_UP = 1;
    public static final int AL_FREQUENCY_SHIFTER_DIRECTION_OFF = 2;
    public static final int AL_FREQUENCY_SHIFTER_MIN_RIGHT_DIRECTION = 0;
    public static final int AL_FREQUENCY_SHIFTER_MAX_RIGHT_DIRECTION = 2;
    public static final int AL_FREQUENCY_SHIFTER_DEFAULT_RIGHT_DIRECTION = 0;
    public static final int AL_VOCAL_MORPHER_MIN_PHONEMEA = 0;
    public static final int AL_VOCAL_MORPHER_MAX_PHONEMEA = 29;
    public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEA = 0;
    public static final int AL_VOCAL_MORPHER_MIN_PHONEMEA_COARSE_TUNING = -24;
    public static final int AL_VOCAL_MORPHER_MAX_PHONEMEA_COARSE_TUNING = 24;
    public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEA_COARSE_TUNING = 0;
    public static final int AL_VOCAL_MORPHER_MIN_PHONEMEB = 0;
    public static final int AL_VOCAL_MORPHER_MAX_PHONEMEB = 29;
    public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEB = 10;
    public static final int AL_VOCAL_MORPHER_MIN_PHONEMEB_COARSE_TUNING = -24;
    public static final int AL_VOCAL_MORPHER_MAX_PHONEMEB_COARSE_TUNING = 24;
    public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEB_COARSE_TUNING = 0;
    public static final int AL_VOCAL_MORPHER_PHONEME_A = 0;
    public static final int AL_VOCAL_MORPHER_PHONEME_E = 1;
    public static final int AL_VOCAL_MORPHER_PHONEME_I = 2;
    public static final int AL_VOCAL_MORPHER_PHONEME_O = 3;
    public static final int AL_VOCAL_MORPHER_PHONEME_U = 4;
    public static final int AL_VOCAL_MORPHER_PHONEME_AA = 5;
    public static final int AL_VOCAL_MORPHER_PHONEME_AE = 6;
    public static final int AL_VOCAL_MORPHER_PHONEME_AH = 7;
    public static final int AL_VOCAL_MORPHER_PHONEME_AO = 8;
    public static final int AL_VOCAL_MORPHER_PHONEME_EH = 9;
    public static final int AL_VOCAL_MORPHER_PHONEME_ER = 10;
    public static final int AL_VOCAL_MORPHER_PHONEME_IH = 11;
    public static final int AL_VOCAL_MORPHER_PHONEME_IY = 12;
    public static final int AL_VOCAL_MORPHER_PHONEME_UH = 13;
    public static final int AL_VOCAL_MORPHER_PHONEME_UW = 14;
    public static final int AL_VOCAL_MORPHER_PHONEME_B = 15;
    public static final int AL_VOCAL_MORPHER_PHONEME_D = 16;
    public static final int AL_VOCAL_MORPHER_PHONEME_F = 17;
    public static final int AL_VOCAL_MORPHER_PHONEME_G = 18;
    public static final int AL_VOCAL_MORPHER_PHONEME_J = 19;
    public static final int AL_VOCAL_MORPHER_PHONEME_K = 20;
    public static final int AL_VOCAL_MORPHER_PHONEME_L = 21;
    public static final int AL_VOCAL_MORPHER_PHONEME_M = 22;
    public static final int AL_VOCAL_MORPHER_PHONEME_N = 23;
    public static final int AL_VOCAL_MORPHER_PHONEME_P = 24;
    public static final int AL_VOCAL_MORPHER_PHONEME_R = 25;
    public static final int AL_VOCAL_MORPHER_PHONEME_S = 26;
    public static final int AL_VOCAL_MORPHER_PHONEME_T = 27;
    public static final int AL_VOCAL_MORPHER_PHONEME_V = 28;
    public static final int AL_VOCAL_MORPHER_PHONEME_Z = 29;
    public static final int AL_VOCAL_MORPHER_WAVEFORM_SINUSOID = 0;
    public static final int AL_VOCAL_MORPHER_WAVEFORM_TRIANGLE = 1;
    public static final int AL_VOCAL_MORPHER_WAVEFORM_SAWTOOTH = 2;
    public static final int AL_VOCAL_MORPHER_MIN_WAVEFORM = 0;
    public static final int AL_VOCAL_MORPHER_MAX_WAVEFORM = 2;
    public static final int AL_VOCAL_MORPHER_DEFAULT_WAVEFORM = 0;
    public static final float AL_VOCAL_MORPHER_MIN_RATE = 0.0;
    public static final float AL_VOCAL_MORPHER_MAX_RATE = 10.0;
    public static final float AL_VOCAL_MORPHER_DEFAULT_RATE = 1.41;
    public static final int AL_PITCH_SHIFTER_MIN_COARSE_TUNE = -12;
    public static final int AL_PITCH_SHIFTER_MAX_COARSE_TUNE = 12;
    public static final int AL_PITCH_SHIFTER_DEFAULT_COARSE_TUNE = 12;
    public static final int AL_PITCH_SHIFTER_MIN_FINE_TUNE = -50;
    public static final int AL_PITCH_SHIFTER_MAX_FINE_TUNE = 50;
    public static final int AL_PITCH_SHIFTER_DEFAULT_FINE_TUNE = 0;
    public static final float AL_RING_MODULATOR_MIN_FREQUENCY = 0.0;
    public static final float AL_RING_MODULATOR_MAX_FREQUENCY = 8000.0;
    public static final float AL_RING_MODULATOR_DEFAULT_FREQUENCY = 440.0;
    public static final float AL_RING_MODULATOR_MIN_HIGHPASS_CUTOFF = 0.0;
    public static final float AL_RING_MODULATOR_MAX_HIGHPASS_CUTOFF = 24000.0;
    public static final float AL_RING_MODULATOR_DEFAULT_HIGHPASS_CUTOFF = 800.0;
    public static final int AL_RING_MODULATOR_SINUSOID = 0;
    public static final int AL_RING_MODULATOR_SAWTOOTH = 1;
    public static final int AL_RING_MODULATOR_SQUARE = 2;
    public static final int AL_RING_MODULATOR_MIN_WAVEFORM = 0;
    public static final int AL_RING_MODULATOR_MAX_WAVEFORM = 2;
    public static final int AL_RING_MODULATOR_DEFAULT_WAVEFORM = 0;
    public static final float AL_AUTOWAH_MIN_ATTACK_TIME = 1.0E-4;
    public static final float AL_AUTOWAH_MAX_ATTACK_TIME = 1.0;
    public static final float AL_AUTOWAH_DEFAULT_ATTACK_TIME = 0.06;
    public static final float AL_AUTOWAH_MIN_RELEASE_TIME = 1.0E-4;
    public static final float AL_AUTOWAH_MAX_RELEASE_TIME = 1.0;
    public static final float AL_AUTOWAH_DEFAULT_RELEASE_TIME = 0.06;
    public static final float AL_AUTOWAH_MIN_RESONANCE = 2.0;
    public static final float AL_AUTOWAH_MAX_RESONANCE = 1000.0;
    public static final float AL_AUTOWAH_DEFAULT_RESONANCE = 1000.0;
    public static final float AL_AUTOWAH_MIN_PEAK_GAIN = 3.0E-5;
    public static final float AL_AUTOWAH_MAX_PEAK_GAIN = 31621.0;
    public static final float AL_AUTOWAH_DEFAULT_PEAK_GAIN = 11.22;
    public static final int AL_COMPRESSOR_MIN_ONOFF = 0;
    public static final int AL_COMPRESSOR_MAX_ONOFF = 1;
    public static final int AL_COMPRESSOR_DEFAULT_ONOFF = 1;
    public static final float AL_EQUALIZER_MIN_LOW_GAIN = 0.126;
    public static final float AL_EQUALIZER_MAX_LOW_GAIN = 7.943;
    public static final float AL_EQUALIZER_DEFAULT_LOW_GAIN = 1.0;
    public static final float AL_EQUALIZER_MIN_LOW_CUTOFF = 50.0;
    public static final float AL_EQUALIZER_MAX_LOW_CUTOFF = 800.0;
    public static final float AL_EQUALIZER_DEFAULT_LOW_CUTOFF = 200.0;
    public static final float AL_EQUALIZER_MIN_MID1_GAIN = 0.126;
    public static final float AL_EQUALIZER_MAX_MID1_GAIN = 7.943;
    public static final float AL_EQUALIZER_DEFAULT_MID1_GAIN = 1.0;
    public static final float AL_EQUALIZER_MIN_MID1_CENTER = 200.0;
    public static final float AL_EQUALIZER_MAX_MID1_CENTER = 3000.0;
    public static final float AL_EQUALIZER_DEFAULT_MID1_CENTER = 500.0;
    public static final float AL_EQUALIZER_MIN_MID1_WIDTH = 0.01;
    public static final float AL_EQUALIZER_MAX_MID1_WIDTH = 1.0;
    public static final float AL_EQUALIZER_DEFAULT_MID1_WIDTH = 1.0;
    public static final float AL_EQUALIZER_MIN_MID2_GAIN = 0.126;
    public static final float AL_EQUALIZER_MAX_MID2_GAIN = 7.943;
    public static final float AL_EQUALIZER_DEFAULT_MID2_GAIN = 1.0;
    public static final float AL_EQUALIZER_MIN_MID2_CENTER = 1000.0;
    public static final float AL_EQUALIZER_MAX_MID2_CENTER = 8000.0;
    public static final float AL_EQUALIZER_DEFAULT_MID2_CENTER = 3000.0;
    public static final float AL_EQUALIZER_MIN_MID2_WIDTH = 0.01;
    public static final float AL_EQUALIZER_MAX_MID2_WIDTH = 1.0;
    public static final float AL_EQUALIZER_DEFAULT_MID2_WIDTH = 1.0;
    public static final float AL_EQUALIZER_MIN_HIGH_GAIN = 0.126;
    public static final float AL_EQUALIZER_MAX_HIGH_GAIN = 7.943;
    public static final float AL_EQUALIZER_DEFAULT_HIGH_GAIN = 1.0;
    public static final float AL_EQUALIZER_MIN_HIGH_CUTOFF = 4000.0;
    public static final float AL_EQUALIZER_MAX_HIGH_CUTOFF = 16000.0;
    public static final float AL_EQUALIZER_DEFAULT_HIGH_CUTOFF = 6000.0;
    public static final float AL_LOWPASS_MIN_GAIN = 0.0;
    public static final float AL_LOWPASS_MAX_GAIN = 1.0;
    public static final float AL_LOWPASS_DEFAULT_GAIN = 1.0;
    public static final float AL_LOWPASS_MIN_GAINHF = 0.0;
    public static final float AL_LOWPASS_MAX_GAINHF = 1.0;
    public static final float AL_LOWPASS_DEFAULT_GAINHF = 1.0;
    public static final float AL_HIGHPASS_MIN_GAIN = 0.0;
    public static final float AL_HIGHPASS_MAX_GAIN = 1.0;
    public static final float AL_HIGHPASS_DEFAULT_GAIN = 1.0;
    public static final float AL_HIGHPASS_MIN_GAINLF = 0.0;
    public static final float AL_HIGHPASS_MAX_GAINLF = 1.0;
    public static final float AL_HIGHPASS_DEFAULT_GAINLF = 1.0;
    public static final float AL_BANDPASS_MIN_GAIN = 0.0;
    public static final float AL_BANDPASS_MAX_GAIN = 1.0;
    public static final float AL_BANDPASS_DEFAULT_GAIN = 1.0;
    public static final float AL_BANDPASS_MIN_GAINHF = 0.0;
    public static final float AL_BANDPASS_MAX_GAINHF = 1.0;
    public static final float AL_BANDPASS_DEFAULT_GAINHF = 1.0;
    public static final float AL_BANDPASS_MIN_GAINLF = 0.0;
    public static final float AL_BANDPASS_MAX_GAINLF = 1.0;
    public static final float AL_BANDPASS_DEFAULT_GAINLF = 1.0;

    // ========== МЕТОДЫ ==========

    protected EXTEfx() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 169
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenEffects, org.lwjgl.openal.ALCapabilities.alDeleteEffects, org.lwjgl.openal.ALCapabilities.alIsEffect, org.lwjgl.openal.ALCapabilities.alEffecti, org.lwjgl.openal.ALCapabilities.alEffectiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nalGenEffects(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenEffects, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenEffects(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGenEffects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGenEffects() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGenEffects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalDeleteEffects(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteEffects, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteEffects(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalDeleteEffects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteEffects(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalDeleteEffects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean alIsEffect(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsEffect, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alEffecti(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEffecti, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalEffectiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEffectiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alEffectiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalEffectiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alEffectf(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEffectf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalEffectfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEffectfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alEffectfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalEffectfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetEffecti(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffecti, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffecti(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetEffecti
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGetEffecti(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetEffecti
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalGetEffectiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffectiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffectiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetEffectiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetEffectf(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffectf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffectf(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetEffectf
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float alGetEffectf(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetEffectf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nalGetEffectfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffectfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffectfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetEffectfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGenFilters(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenFilters, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenFilters(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGenFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGenFilters() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGenFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalDeleteFilters(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteFilters, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteFilters(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalDeleteFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteFilters(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalDeleteFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean alIsFilter(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsFilter, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alFilteri(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alFilteri, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalFilteriv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alFilteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alFilteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalFilteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alFilterf(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alFilterf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalFilterfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alFilterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alFilterfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalFilterfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetFilteri(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilteri, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilteri(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetFilteri
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGetFilteri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetFilteri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalGetFilteriv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetFilteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetFilterf(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilterf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilterf(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetFilterf
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float alGetFilterf(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetFilterf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nalGetFilterfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilterfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetFilterfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGenAuxiliaryEffectSlots(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenAuxiliaryEffectSlots, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenAuxiliaryEffectSlots(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGenAuxiliaryEffectSlots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGenAuxiliaryEffectSlots() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGenAuxiliaryEffectSlots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalDeleteAuxiliaryEffectSlots(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteAuxiliaryEffectSlots, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteAuxiliaryEffectSlots(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalDeleteAuxiliaryEffectSlots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteAuxiliaryEffectSlots(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalDeleteAuxiliaryEffectSlots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean alIsAuxiliaryEffectSlot(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeZ
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alIsAuxiliaryEffectSlot, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alAuxiliaryEffectSloti(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alAuxiliaryEffectSloti, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalAuxiliaryEffectSlotiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alAuxiliaryEffectSlotiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alAuxiliaryEffectSlotiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalAuxiliaryEffectSlotiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alAuxiliaryEffectSlotf(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alAuxiliaryEffectSlotf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalAuxiliaryEffectSlotfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alAuxiliaryEffectSlotfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alAuxiliaryEffectSlotfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalAuxiliaryEffectSlotfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetAuxiliaryEffectSloti(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSloti, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSloti(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetAuxiliaryEffectSloti
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int alGetAuxiliaryEffectSloti(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetAuxiliaryEffectSloti
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nalGetAuxiliaryEffectSlotiv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSlotiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSlotiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetAuxiliaryEffectSlotiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nalGetAuxiliaryEffectSlotf(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSlotf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSlotf(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetAuxiliaryEffectSlotf
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float alGetAuxiliaryEffectSlotf(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetAuxiliaryEffectSlotf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void nalGetAuxiliaryEffectSlotfv(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSlotfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSlotfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.openal.EXTEfx.nalGetAuxiliaryEffectSlotfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenEffects(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenEffects, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteEffects(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteEffects, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alEffectiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEffectiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alEffectfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alEffectfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffecti(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffecti, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffectiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffectiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffectf(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffectf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetEffectfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetEffectfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenFilters(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenFilters, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteFilters(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteFilters, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alFilteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alFilteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alFilterfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alFilterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilteri(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilteri, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilterf(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilterf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetFilterfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetFilterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGenAuxiliaryEffectSlots(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGenAuxiliaryEffectSlots, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alDeleteAuxiliaryEffectSlots(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeleteAuxiliaryEffectSlots, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alAuxiliaryEffectSlotiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alAuxiliaryEffectSlotiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alAuxiliaryEffectSlotfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alAuxiliaryEffectSlotfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSloti(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSloti, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSlotiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSlotiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSlotf(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSlotf, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alGetAuxiliaryEffectSlotfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alGetAuxiliaryEffectSlotfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
