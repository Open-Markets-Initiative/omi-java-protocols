package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the ClientUserInformationReportingMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Vendor Supplied System reports the number of client users connected to it at the current time to the Market Data GateWay front-end processor at regular intervals. Only the Vendor Supplied System of a vendor sends this message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientUserInformationReportingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client User Information Reporting Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 0;

    /**
     * Where {@link #versionCode()} starts, from the message's start.
     */
    public static final int VERSION_CODE_OFFSET = 8;

    /**
     * Where {@link #userNum()} starts, from the message's start.
     */
    public static final int USER_NUM_OFFSET = 24;

    private final TextView versionCodeView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientUserInformationReportingMessage() {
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
     * Originated time of data
     *
     * @return the value
     */
    public long origTime() {
        return Codec.getLongBE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Code of version
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView versionCode() {
        return versionCodeView.wrap(buffer, offset + VERSION_CODE_OFFSET);
    }

    /**
     * The number of client users connected to this Vendor Supplied System at the current time
     *
     * @return the value
     */
    public int userNum() {
        return Codec.getShortBE(buffer, offset + USER_NUM_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origTime=").append(origTime());
        builder.append(", versionCode=").append(versionCode());
        builder.append(", userNum=").append(userNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
