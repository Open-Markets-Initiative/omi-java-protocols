package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

/**
 * N=User requested (Simple Instruments), n=User requested (Complex Instruments), K=Post-Killswitch (All Instruments)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReentryScope {

    /**
     * User requested (Simple Instruments)
     */
    USER_REQUESTED_SIMPLE('N'),

    /**
     * User requested (Complex Instruments)
     */
    USER_REQUESTED_COMPLEX('n'),

    /**
     * Post-Killswitch (All Instruments)
     */
    POST_KILLSWITCH('K');

    private static final ReentryScope[] BY_WIRE = new ReentryScope[256];

    static {
        for (ReentryScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReentryScope(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ReentryScope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
