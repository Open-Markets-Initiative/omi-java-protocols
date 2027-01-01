package omi.flyweights.eurex.t7.eti.fbe.v12_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v12_1.enums.QuotingStatus;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Srqs Quote Entry Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SrqsQuoteEntryGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 136;

    /**
     * Where {@link #transactTime()} starts, from the entry's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #expireTime()} starts, from the entry's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 8;

    /**
     * Where {@link #quoteId()} starts, from the entry's start.
     */
    public static final int QUOTE_ID_OFFSET = 16;

    /**
     * Where {@link #secondaryQuoteId()} starts, from the entry's start.
     */
    public static final int SECONDARY_QUOTE_ID_OFFSET = 24;

    /**
     * Where {@link #bidPx()} starts, from the entry's start.
     */
    public static final int BID_PX_OFFSET = 32;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 40;

    /**
     * The decimal places of {@link #bidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SIZE_DECIMALS = 4;

    /**
     * Where {@link #offerPx()} starts, from the entry's start.
     */
    public static final int OFFER_PX_OFFSET = 48;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 56;

    /**
     * The decimal places of {@link #offerSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #underlyingPx()} starts, from the entry's start.
     */
    public static final int UNDERLYING_PX_OFFSET = 64;

    /**
     * The decimal places of {@link #underlyingPx()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PX_DECIMALS = 8;

    /**
     * Where {@link #underlyingDeltaPercentage()} starts, from the entry's start.
     */
    public static final int UNDERLYING_DELTA_PERCENTAGE_OFFSET = 72;

    /**
     * The decimal places of {@link #underlyingDeltaPercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_DELTA_PERCENTAGE_DECIMALS = 4;

    /**
     * Where {@link #quoteRefPrice()} starts, from the entry's start.
     */
    public static final int QUOTE_REF_PRICE_OFFSET = 80;

    /**
     * The decimal places of {@link #quoteRefPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_REF_PRICE_DECIMALS = 8;

    /**
     * Where {@link #partyIdExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_ID_EXECUTING_TRADER_OFFSET = 88;

    /**
     * Where {@link #negotiationId()} starts, from the entry's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 92;

    /**
     * Where {@link #quotingStatus()} starts, from the entry's start.
     */
    public static final int QUOTING_STATUS_OFFSET = 96;

    /**
     * Where {@link #firmNegotiationId()} starts, from the entry's start.
     */
    public static final int FIRM_NEGOTIATION_ID_OFFSET = 97;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 117;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 122;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the entry's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 128;

    private final TextView firmNegotiationIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SrqsQuoteEntryGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Secondary Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryQuoteId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_QUOTE_ID_OFFSET);
    }

    /**
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Bid Size
     *
     * @return the raw integer, the value times ten to the power of BID_SIZE_DECIMALS
     */
    public long bidSize() {
        return Codec.getLongLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * Offer Size
     *
     * @return the raw integer, the value times ten to the power of OFFER_SIZE_DECIMALS
     */
    public long offerSize() {
        return Codec.getLongLE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * Underlying Px
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PX_DECIMALS
     */
    public long underlyingPx() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PX_OFFSET);
    }

    /**
     * Underlying Delta Percentage
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_DELTA_PERCENTAGE_DECIMALS
     */
    public long underlyingDeltaPercentage() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_DELTA_PERCENTAGE_OFFSET);
    }

    /**
     * Quote Ref Price
     *
     * @return the raw integer, the value times ten to the power of QUOTE_REF_PRICE_DECIMALS
     */
    public long quoteRefPrice() {
        return Codec.getLongLE(buffer, offset + QUOTE_REF_PRICE_OFFSET);
    }

    /**
     * Party Id Executing Trader
     *
     * @return the value
     */
    public long partyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quoting Status
     *
     * @return the value, or null when the protocol declares none for {@link #quotingStatusRaw()}
     */
    public QuotingStatus quotingStatus() {
        return QuotingStatus.get(quotingStatusRaw());
    }

    /**
     * Quoting Status
     *
     * @return the value as it was sent
     */
    public short quotingStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Firm Negotiation Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmNegotiationId() {
        return firmNegotiationIdView.wrap(buffer, offset + FIRM_NEGOTIATION_ID_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyEnteringTrader() {
        return partyEnteringTraderView.wrap(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", secondaryQuoteId=").append(Long.toUnsignedString(secondaryQuoteId()));
        builder.append(", bidPx=").append(bidPx());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", offerSize=").append(offerSize());
        builder.append(", underlyingPx=").append(underlyingPx());
        builder.append(", underlyingDeltaPercentage=").append(underlyingDeltaPercentage());
        builder.append(", quoteRefPrice=").append(quoteRefPrice());
        builder.append(", partyIdExecutingTrader=").append(partyIdExecutingTrader());
        builder.append(", negotiationId=").append(negotiationId());
        QuotingStatus quotingStatus = quotingStatus();
        if (quotingStatus == null) {
            builder.append(", quotingStatus=").append(quotingStatusRaw());
        }
        else {
            builder.append(", quotingStatus=").append(quotingStatus.name());
        }
        builder.append(", firmNegotiationId=").append(firmNegotiationId());
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", partyEnteringTrader=").append(partyEnteringTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
