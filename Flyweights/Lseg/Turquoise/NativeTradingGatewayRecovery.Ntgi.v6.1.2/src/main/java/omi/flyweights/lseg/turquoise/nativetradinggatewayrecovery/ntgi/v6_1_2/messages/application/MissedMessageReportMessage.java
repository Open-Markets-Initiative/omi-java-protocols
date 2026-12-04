package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums.MissedMessageReportResponseType;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;

/**
 * Represents the MissedMessageReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the Server to communicate the result of a Missed Message Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MissedMessageReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Missed Message Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #missedMessageReportResponseType()} starts, from the message's start.
     */
    public static final int MISSED_MESSAGE_REPORT_RESPONSE_TYPE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MissedMessageReportMessage() {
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
     * Whether all requested messages have been sent.
     *
     * @return the value, or null when the protocol declares none for {@link #missedMessageReportResponseTypeRaw()}
     */
    public MissedMessageReportResponseType missedMessageReportResponseType() {
        return MissedMessageReportResponseType.get(missedMessageReportResponseTypeRaw());
    }

    /**
     * Whether all requested messages have been sent.
     *
     * @return the value as it was sent
     */
    public byte missedMessageReportResponseTypeRaw() {
        return buffer.getByte(offset + MISSED_MESSAGE_REPORT_RESPONSE_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MissedMessageReportResponseType missedMessageReportResponseType = missedMessageReportResponseType();
        if (missedMessageReportResponseType == null) {
            builder.append("missedMessageReportResponseType=").append(missedMessageReportResponseTypeRaw());
        }
        else {
            builder.append("missedMessageReportResponseType=").append(missedMessageReportResponseType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
