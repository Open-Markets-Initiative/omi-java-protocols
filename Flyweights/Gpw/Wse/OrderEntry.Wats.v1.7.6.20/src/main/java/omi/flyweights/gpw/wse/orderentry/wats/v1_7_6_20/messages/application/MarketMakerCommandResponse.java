package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.CommandResult;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.RejectionCode;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

/**
 * Represents the MarketMakerCommandResponse message from the OrderEntry protocol.
 *
 * <p>
 * The response to the Market Maker command
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketMakerCommandResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Maker Command Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #refId()} starts, from the message's start.
     */
    public static final int REF_ID_OFFSET = 0;

    /**
     * Where {@link #commandResult()} starts, from the message's start.
     */
    public static final int COMMAND_RESULT_OFFSET = 4;

    /**
     * Where {@link #rejectionCode()} starts, from the message's start.
     */
    public static final int REJECTION_CODE_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketMakerCommandResponse() {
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
     * A reference id to the Market Maker command request message
     *
     * @return the value
     */
    public long refId() {
        return Codec.getIntLE(buffer, offset + REF_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Confirmation of achieving the intended action. If the action (e.g., Buy Only state) has already been achieved before the command, the result will be positive
     *
     * @return the value, or null when the protocol declares none for {@link #commandResultRaw()}
     */
    public CommandResult commandResult() {
        return CommandResult.get(commandResultRaw());
    }

    /**
     * Confirmation of achieving the intended action. If the action (e.g., Buy Only state) has already been achieved before the command, the result will be positive
     *
     * @return the value as it was sent
     */
    public short commandResultRaw() {
        return (short) (buffer.getByte(offset + COMMAND_RESULT_OFFSET) & 0xFF);
    }

    /**
     * Reason for rejecting the Market Maker command
     *
     * @return the value, or null when the protocol declares none for {@link #rejectionCodeRaw()}
     */
    public RejectionCode rejectionCode() {
        return RejectionCode.get(rejectionCodeRaw());
    }

    /**
     * Reason for rejecting the Market Maker command
     *
     * @return the value as it was sent
     */
    public int rejectionCodeRaw() {
        return Codec.getShortLE(buffer, offset + REJECTION_CODE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("refId=").append(refId());
        CommandResult commandResult = commandResult();
        if (commandResult == null) {
            builder.append(", commandResult=").append(commandResultRaw());
        }
        else {
            builder.append(", commandResult=").append(commandResult.name());
        }
        RejectionCode rejectionCode = rejectionCode();
        if (rejectionCode == null) {
            builder.append(", rejectionCode=").append(rejectionCodeRaw());
        }
        else {
            builder.append(", rejectionCode=").append(rejectionCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
