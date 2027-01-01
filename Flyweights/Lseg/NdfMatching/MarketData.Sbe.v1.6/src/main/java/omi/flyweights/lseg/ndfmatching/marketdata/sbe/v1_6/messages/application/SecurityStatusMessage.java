package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MdHaltReason;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MdSecurityTradingStatus;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MdSubBookType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the SecurityStatusMessage message from the MarketData protocol.
 *
 * <p>
 * SecurityStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 8;

    /**
     * Where {@link #applSeqNo()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NO_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #mdSecurityTradingStatus()} starts, from the message's start.
     */
    public static final int MD_SECURITY_TRADING_STATUS_OFFSET = 34;

    /**
     * Where {@link #mdSubBookType()} starts, from the message's start.
     */
    public static final int MD_SUB_BOOK_TYPE_OFFSET = 35;

    /**
     * Where {@link #mdHaltReason()} starts, from the message's start.
     */
    public static final int MD_HALT_REASON_OFFSET = 36;

    private final TextView applIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * ApplID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applId() {
        return applIdView.wrap(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * ApplID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applIdRaw() {
        return Codec.getLongBE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * ApplSeqNo
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNo() {
        return Codec.getLongBE(buffer, offset + APPL_SEQ_NO_OFFSET);
    }

    /**
     * SecurityID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * MDSecurityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #mdSecurityTradingStatusRaw()}
     */
    public MdSecurityTradingStatus mdSecurityTradingStatus() {
        return MdSecurityTradingStatus.get(mdSecurityTradingStatusRaw());
    }

    /**
     * MDSecurityTradingStatus
     *
     * @return the value as it was sent
     */
    public short mdSecurityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + MD_SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * MDSubBookType
     *
     * @return the value, or null when the protocol declares none for {@link #mdSubBookTypeRaw()}
     */
    public MdSubBookType mdSubBookType() {
        return MdSubBookType.get(mdSubBookTypeRaw());
    }

    /**
     * MDSubBookType
     *
     * @return the value as it was sent
     */
    public short mdSubBookTypeRaw() {
        return (short) (buffer.getByte(offset + MD_SUB_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MDHaltReason
     *
     * @return the value, or null when the protocol declares none for {@link #mdHaltReasonRaw()}
     */
    public MdHaltReason mdHaltReason() {
        return MdHaltReason.get(mdHaltReasonRaw());
    }

    /**
     * MDHaltReason
     *
     * @return the value as it was sent
     */
    public short mdHaltReasonRaw() {
        return (short) (buffer.getByte(offset + MD_HALT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", applId=").append(applId());
        builder.append(", applSeqNo=").append(Long.toUnsignedString(applSeqNo()));
        builder.append(", securityId=").append(securityId());
        MdSecurityTradingStatus mdSecurityTradingStatus = mdSecurityTradingStatus();
        if (mdSecurityTradingStatus == null) {
            builder.append(", mdSecurityTradingStatus=").append(mdSecurityTradingStatusRaw());
        }
        else {
            builder.append(", mdSecurityTradingStatus=").append(mdSecurityTradingStatus.name());
        }
        MdSubBookType mdSubBookType = mdSubBookType();
        if (mdSubBookType == null) {
            builder.append(", mdSubBookType=").append(mdSubBookTypeRaw());
        }
        else {
            builder.append(", mdSubBookType=").append(mdSubBookType.name());
        }
        MdHaltReason mdHaltReason = mdHaltReason();
        if (mdHaltReason == null) {
            builder.append(", mdHaltReason=").append(mdHaltReasonRaw());
        }
        else {
            builder.append(", mdHaltReason=").append(mdHaltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
