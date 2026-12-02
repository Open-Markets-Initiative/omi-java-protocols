package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums.ResetStartEndFlag;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the ResetMessage message from the MarketByOrder protocol.
 *
 * <p>
 * A tag requesting the resetting (i.e. cancellation) of all distributed information. When the user receives this tag, the user must clear all valid A tags.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #resetStartEndFlag()} starts, from the message's start.
     */
    public static final int RESET_START_END_FLAG_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetMessage() {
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
     * When TSE needs to reset all distributed data, this indicates the start or end of the process
     *
     * @return the value, or null when the protocol declares none for {@link #resetStartEndFlagRaw()}
     */
    public ResetStartEndFlag resetStartEndFlag() {
        return ResetStartEndFlag.get(resetStartEndFlagRaw());
    }

    /**
     * When TSE needs to reset all distributed data, this indicates the start or end of the process
     *
     * @return the value as it was sent
     */
    public short resetStartEndFlagRaw() {
        return (short) (buffer.getByte(offset + RESET_START_END_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ResetStartEndFlag resetStartEndFlag = resetStartEndFlag();
        if (resetStartEndFlag == null) {
            builder.append("resetStartEndFlag=").append(resetStartEndFlagRaw());
        }
        else {
            builder.append("resetStartEndFlag=").append(resetStartEndFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
