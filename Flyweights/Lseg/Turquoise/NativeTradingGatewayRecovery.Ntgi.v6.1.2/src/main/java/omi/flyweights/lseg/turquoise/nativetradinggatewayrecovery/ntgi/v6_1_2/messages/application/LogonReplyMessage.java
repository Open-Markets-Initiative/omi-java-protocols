package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.TextView;

/**
 * Represents the LogonReplyMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the server to acknowledge a Participant's Logon.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonReplyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Reply Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 0;

    /**
     * Where {@link #passwordExpiryDayCount()} starts, from the message's start.
     */
    public static final int PASSWORD_EXPIRY_DAY_COUNT_OFFSET = 4;

    private final TextView passwordExpiryDayCountView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonReplyMessage() {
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
     * Code specifying the reason for the reject.
     *
     * @return the value
     */
    public int rejectCode() {
        return Codec.getIntLE(buffer, offset + REJECT_CODE_OFFSET);
    }

    /**
     * The number of days before the password will expire.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView passwordExpiryDayCount() {
        return passwordExpiryDayCountView.wrap(buffer, offset + PASSWORD_EXPIRY_DAY_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("rejectCode=").append(rejectCode());
        builder.append(", passwordExpiryDayCount=").append(passwordExpiryDayCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
