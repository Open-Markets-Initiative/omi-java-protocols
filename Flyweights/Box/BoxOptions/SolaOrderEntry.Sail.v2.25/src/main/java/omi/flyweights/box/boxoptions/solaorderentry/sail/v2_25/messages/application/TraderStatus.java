package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.RiskTeamLockOut;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.TraderLockOut;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the TraderStatus message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TraderStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trader Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #traderLockOut()} starts, from the message's start.
     */
    public static final int TRADER_LOCK_OUT_OFFSET = 8;

    /**
     * Where {@link #riskTeamLockOut()} starts, from the message's start.
     */
    public static final int RISK_TEAM_LOCK_OUT_OFFSET = 9;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TraderStatus() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * L: Locked U: Unlocked The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
     *
     * @return the value, or null when the protocol declares none for {@link #traderLockOutRaw()}
     */
    public TraderLockOut traderLockOut() {
        return TraderLockOut.get(traderLockOutRaw());
    }

    /**
     * L: Locked U: Unlocked The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
     *
     * @return the value as it was sent
     */
    public char traderLockOutRaw() {
        return (char) (buffer.getByte(offset + TRADER_LOCK_OUT_OFFSET) & 0xFF);
    }

    /**
     * L: Locked U: Unlocked The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
     *
     * @return the value, or null when the protocol declares none for {@link #riskTeamLockOutRaw()}
     */
    public RiskTeamLockOut riskTeamLockOut() {
        return RiskTeamLockOut.get(riskTeamLockOutRaw());
    }

    /**
     * L: Locked U: Unlocked The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
     *
     * @return the value as it was sent
     */
    public char riskTeamLockOutRaw() {
        return (char) (buffer.getByte(offset + RISK_TEAM_LOCK_OUT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        TraderLockOut traderLockOut = traderLockOut();
        if (traderLockOut == null) {
            builder.append(", traderLockOut=").append(traderLockOutRaw());
        }
        else {
            builder.append(", traderLockOut=").append(traderLockOut.name());
        }
        RiskTeamLockOut riskTeamLockOut = riskTeamLockOut();
        if (riskTeamLockOut == null) {
            builder.append(", riskTeamLockOut=").append(riskTeamLockOutRaw());
        }
        else {
            builder.append(", riskTeamLockOut=").append(riskTeamLockOut.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
