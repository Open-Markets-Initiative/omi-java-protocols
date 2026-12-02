package omi.flyweights.cboe.titaniumconsolidated.oneoptions.spin.v1_0_10.enums;

/**
 * Accepted or reason for reject.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReplayResponseStatus {

    /**
     * Accepted
     */
    ACCEPTED('A'),

    /**
     * Out Of Range Sequence Must Be 0
     */
    OUT_OF_RANGE_SEQUENCE_MUST_BE_0('O'),

    /**
     * Trade Replay Functionality Is Not Available On This Unit
     */
    TRADE_REPLAY_FUNCTIONALITY_IS_NOT_AVAILABLE_ON_THIS_UNIT('U'),

    /**
     * Spin Already In Progress Only One Spin Can Be Running At A Time
     */
    SPIN_ALREADY_IN_PROGRESS_ONLY_ONE_SPIN_CAN_BE_RUNNING_AT_A_TIME('S');

    private static final TradeReplayResponseStatus[] BY_WIRE = new TradeReplayResponseStatus[256];

    static {
        for (TradeReplayResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeReplayResponseStatus(char wire) {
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
    public static TradeReplayResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
