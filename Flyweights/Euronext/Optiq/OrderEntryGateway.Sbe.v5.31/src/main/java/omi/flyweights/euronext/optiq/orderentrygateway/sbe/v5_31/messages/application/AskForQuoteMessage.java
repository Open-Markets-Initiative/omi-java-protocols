package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.enums.AfqReason;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.types.TextView;

/**
 * Represents the AskForQuoteMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * AskForQuoteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AskForQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ask For Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 12;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 16;

    /**
     * Where {@link #afqReason()} starts, from the message's start.
     */
    public static final int AFQ_REASON_OFFSET = 17;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AskForQuoteMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * aFQReason
     *
     * @return the value, or null when the protocol declares none for {@link #afqReasonRaw()}
     */
    public AfqReason afqReason() {
        return AfqReason.get(afqReasonRaw());
    }

    /**
     * aFQReason
     *
     * @return the value as it was sent
     */
    public short afqReasonRaw() {
        return (short) (buffer.getByte(offset + AFQ_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        AfqReason afqReason = afqReason();
        if (afqReason == null) {
            builder.append(", afqReason=").append(afqReasonRaw());
        }
        else {
            builder.append(", afqReason=").append(afqReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
