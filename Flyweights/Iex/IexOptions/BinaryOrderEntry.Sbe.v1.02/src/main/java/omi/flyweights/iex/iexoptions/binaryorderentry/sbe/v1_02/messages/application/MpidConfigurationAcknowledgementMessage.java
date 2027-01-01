package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.AllowIsoDay;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.AllowIsoioc;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.AllowMarketOrders;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.MpidStatus;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.TextView;

/**
 * Represents the MpidConfigurationAcknowledgementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * MPIDConfigurationAcknowledgementMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MpidConfigurationAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mpid Configuration Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 8;

    /**
     * Where {@link #mpidStatus()} starts, from the message's start.
     */
    public static final int MPID_STATUS_OFFSET = 12;

    /**
     * Where {@link #member()} starts, from the message's start.
     */
    public static final int MEMBER_OFFSET = 13;

    /**
     * Where {@link #maxQty()} starts, from the message's start.
     */
    public static final int MAX_QTY_OFFSET = 21;

    /**
     * Where {@link #maxNotional()} starts, from the message's start.
     */
    public static final int MAX_NOTIONAL_OFFSET = 25;

    /**
     * The decimal places of {@link #maxNotional()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_NOTIONAL_DECIMALS = 8;

    /**
     * Where {@link #defaultAccount()} starts, from the message's start.
     */
    public static final int DEFAULT_ACCOUNT_OFFSET = 33;

    /**
     * Where {@link #defaultOptionalData()} starts, from the message's start.
     */
    public static final int DEFAULT_OPTIONAL_DATA_OFFSET = 49;

    /**
     * Where {@link #defaultClearingAccount()} starts, from the message's start.
     */
    public static final int DEFAULT_CLEARING_ACCOUNT_OFFSET = 65;

    /**
     * Where {@link #allowMarketOrders()} starts, from the message's start.
     */
    public static final int ALLOW_MARKET_ORDERS_OFFSET = 69;

    /**
     * Where {@link #allowIsoioc()} starts, from the message's start.
     */
    public static final int ALLOW_ISOIOC_OFFSET = 70;

    /**
     * Where {@link #allowIsoDay()} starts, from the message's start.
     */
    public static final int ALLOW_ISO_DAY_OFFSET = 71;

    /**
     * Where {@link #maxDuplicative()} starts, from the message's start.
     */
    public static final int MAX_DUPLICATIVE_OFFSET = 72;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView memberView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView defaultAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView defaultOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView defaultClearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MpidConfigurationAcknowledgementMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mpidStatus
     *
     * @return the value, or null when the protocol declares none for {@link #mpidStatusRaw()}
     */
    public MpidStatus mpidStatus() {
        return MpidStatus.get(mpidStatusRaw());
    }

    /**
     * mpidStatus
     *
     * @return the value as it was sent
     */
    public byte mpidStatusRaw() {
        return buffer.getByte(offset + MPID_STATUS_OFFSET);
    }

    /**
     * member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView member() {
        return memberView.wrap(buffer, offset + MEMBER_OFFSET);
    }

    /**
     * member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberRaw() {
        return Codec.getLongBE(buffer, offset + MEMBER_OFFSET);
    }

    /**
     * maxQty
     *
     * @return the value
     */
    public long maxQty() {
        return Codec.getIntLE(buffer, offset + MAX_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * maxNotional
     *
     * @return the raw integer, the value times ten to the power of MAX_NOTIONAL_DECIMALS
     */
    public long maxNotional() {
        return Codec.getLongLE(buffer, offset + MAX_NOTIONAL_OFFSET);
    }

    /**
     * defaultAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultAccount() {
        return defaultAccountView.wrap(buffer, offset + DEFAULT_ACCOUNT_OFFSET);
    }

    /**
     * defaultOptionalData
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultOptionalData() {
        return defaultOptionalDataView.wrap(buffer, offset + DEFAULT_OPTIONAL_DATA_OFFSET);
    }

    /**
     * defaultClearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultClearingAccount() {
        return defaultClearingAccountView.wrap(buffer, offset + DEFAULT_CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * defaultClearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long defaultClearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + DEFAULT_CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * allowMarketOrders
     *
     * @return the value, or null when the protocol declares none for {@link #allowMarketOrdersRaw()}
     */
    public AllowMarketOrders allowMarketOrders() {
        return AllowMarketOrders.get(allowMarketOrdersRaw());
    }

    /**
     * allowMarketOrders
     *
     * @return the value as it was sent
     */
    public short allowMarketOrdersRaw() {
        return (short) (buffer.getByte(offset + ALLOW_MARKET_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * allowISOIOC
     *
     * @return the value, or null when the protocol declares none for {@link #allowIsoiocRaw()}
     */
    public AllowIsoioc allowIsoioc() {
        return AllowIsoioc.get(allowIsoiocRaw());
    }

    /**
     * allowISOIOC
     *
     * @return the value as it was sent
     */
    public short allowIsoiocRaw() {
        return (short) (buffer.getByte(offset + ALLOW_ISOIOC_OFFSET) & 0xFF);
    }

    /**
     * allowISODay
     *
     * @return the value, or null when the protocol declares none for {@link #allowIsoDayRaw()}
     */
    public AllowIsoDay allowIsoDay() {
        return AllowIsoDay.get(allowIsoDayRaw());
    }

    /**
     * allowISODay
     *
     * @return the value as it was sent
     */
    public short allowIsoDayRaw() {
        return (short) (buffer.getByte(offset + ALLOW_ISO_DAY_OFFSET) & 0xFF);
    }

    /**
     * maxDuplicative
     *
     * @return the value
     */
    public long maxDuplicative() {
        return Codec.getIntLE(buffer, offset + MAX_DUPLICATIVE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        MpidStatus mpidStatus = mpidStatus();
        if (mpidStatus == null) {
            builder.append(", mpidStatus=").append(mpidStatusRaw());
        }
        else {
            builder.append(", mpidStatus=").append(mpidStatus.name());
        }
        builder.append(", member=").append(member());
        builder.append(", maxQty=").append(maxQty());
        builder.append(", maxNotional=").append(maxNotional());
        builder.append(", defaultAccount=").append(defaultAccount());
        builder.append(", defaultOptionalData=").append(defaultOptionalData());
        builder.append(", defaultClearingAccount=").append(defaultClearingAccount());
        AllowMarketOrders allowMarketOrders = allowMarketOrders();
        if (allowMarketOrders == null) {
            builder.append(", allowMarketOrders=").append(allowMarketOrdersRaw());
        }
        else {
            builder.append(", allowMarketOrders=").append(allowMarketOrders.name());
        }
        AllowIsoioc allowIsoioc = allowIsoioc();
        if (allowIsoioc == null) {
            builder.append(", allowIsoioc=").append(allowIsoiocRaw());
        }
        else {
            builder.append(", allowIsoioc=").append(allowIsoioc.name());
        }
        AllowIsoDay allowIsoDay = allowIsoDay();
        if (allowIsoDay == null) {
            builder.append(", allowIsoDay=").append(allowIsoDayRaw());
        }
        else {
            builder.append(", allowIsoDay=").append(allowIsoDay.name());
        }
        builder.append(", maxDuplicative=").append(maxDuplicative());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
