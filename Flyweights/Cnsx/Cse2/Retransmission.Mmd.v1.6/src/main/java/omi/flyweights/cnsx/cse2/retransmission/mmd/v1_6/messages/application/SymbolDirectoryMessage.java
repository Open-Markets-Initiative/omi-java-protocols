package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.ListingMarket;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.ListingTier;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.StockGroup;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the SymbolDirectoryMessage message from the Retransmission protocol.
 *
 * <p>
 * Static properties of a symbol. Sent for every symbol in the morning, and again during the day if a symbol changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 195;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 16;

    /**
     * Where {@link #secName()} starts, from the message's start.
     */
    public static final int SEC_NAME_OFFSET = 28;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 43;

    /**
     * Where {@link #stockGroup()} starts, from the message's start.
     */
    public static final int STOCK_GROUP_OFFSET = 46;

    /**
     * Where {@link #listing()} starts, from the message's start.
     */
    public static final int LISTING_OFFSET = 54;

    /**
     * Where {@link #expiry()} starts, from the message's start.
     */
    public static final int EXPIRY_OFFSET = 62;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 70;

    /**
     * Where {@link #settlementTerm()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERM_OFFSET = 74;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 82;

    /**
     * Where {@link #previousClosingPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSING_PRICE_OFFSET = 83;

    /**
     * The decimal places of {@link #previousClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #listingTier()} starts, from the message's start.
     */
    public static final int LISTING_TIER_OFFSET = 87;

    /**
     * Where {@link #marketMakerName()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_NAME_OFFSET = 88;

    /**
     * Where {@link #marketMakerPhoneNumber()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_PHONE_NUMBER_OFFSET = 108;

    /**
     * Where {@link #fullSecName()} starts, from the message's start.
     */
    public static final int FULL_SEC_NAME_OFFSET = 120;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(12, (byte) ' ', false, true);

    private final TextView secNameView = new TextView(15, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView settlementTermView = new TextView(8, (byte) ' ', false, true);

    private final TextView marketMakerNameView = new TextView(20, (byte) ' ', false, true);

    private final TextView marketMakerPhoneNumberView = new TextView(12, (byte) ' ', false, true);

    private final TextView fullSecNameView = new TextView(75, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolDirectoryMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * CUSIP code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * Short security name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secName() {
        return secNameView.wrap(buffer, offset + SEC_NAME_OFFSET);
    }

    /**
     * Trading currency.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Trading currency.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Stock Group.
     *
     * @return the value, or null when the protocol declares none for {@link #stockGroupRaw()}
     */
    public StockGroup stockGroup() {
        return StockGroup.get(stockGroupRaw());
    }

    /**
     * Stock Group.
     *
     * @return the value as it was sent
     */
    public long stockGroupRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_GROUP_OFFSET);
    }

    /**
     * YYYYMMDD. 0 represents no listing date.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long listing() {
        return Codec.getLongBE(buffer, offset + LISTING_OFFSET);
    }

    /**
     * YYYYMMDD. 0 represents no expiry date.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long expiry() {
        return Codec.getLongBE(buffer, offset + EXPIRY_OFFSET);
    }

    /**
     * Lot size for the Symbol. Based on Reference price, lot size will be calculated at Start of Day.
     *
     * @return the value
     */
    public long lotSize() {
        return Codec.getIntBE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementTerm() {
        return settlementTermView.wrap(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * Override Settlement Term. "T" = Cash Today (T+0), "N" = Non-Net, "R" = Non-Resident, or a Special Settlement Date in YYYYMMDD format. Left blank " " if default settlement.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementTermRaw() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_TERM_OFFSET);
    }

    /**
     * Listing market of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * Listing market of the security.
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Adjusted previous closing price.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_CLOSING_PRICE_DECIMALS
     */
    public long previousClosingPrice() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Listing tier of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #listingTierRaw()}
     */
    public ListingTier listingTier() {
        return ListingTier.get(listingTierRaw());
    }

    /**
     * Listing tier of the security.
     *
     * @return the value as it was sent
     */
    public short listingTierRaw() {
        return (short) (buffer.getByte(offset + LISTING_TIER_OFFSET) & 0xFF);
    }

    /**
     * Market Maker name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerName() {
        return marketMakerNameView.wrap(buffer, offset + MARKET_MAKER_NAME_OFFSET);
    }

    /**
     * Market Maker phone number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerPhoneNumber() {
        return marketMakerPhoneNumberView.wrap(buffer, offset + MARKET_MAKER_PHONE_NUMBER_OFFSET);
    }

    /**
     * Long security name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fullSecName() {
        return fullSecNameView.wrap(buffer, offset + FULL_SEC_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", secName=").append(secName());
        builder.append(", currency=").append(currency());
        StockGroup stockGroup = stockGroup();
        if (stockGroup == null) {
            builder.append(", stockGroup=").append(stockGroupRaw());
        }
        else {
            builder.append(", stockGroup=").append(stockGroup.name());
        }
        builder.append(", listing=").append(Long.toUnsignedString(listing()));
        builder.append(", expiry=").append(Long.toUnsignedString(expiry()));
        builder.append(", lotSize=").append(lotSize());
        builder.append(", settlementTerm=").append(settlementTerm());
        ListingMarket listingMarket = listingMarket();
        if (listingMarket == null) {
            builder.append(", listingMarket=").append(listingMarketRaw());
        }
        else {
            builder.append(", listingMarket=").append(listingMarket.name());
        }
        builder.append(", previousClosingPrice=").append(previousClosingPrice());
        ListingTier listingTier = listingTier();
        if (listingTier == null) {
            builder.append(", listingTier=").append(listingTierRaw());
        }
        else {
            builder.append(", listingTier=").append(listingTier.name());
        }
        builder.append(", marketMakerName=").append(marketMakerName());
        builder.append(", marketMakerPhoneNumber=").append(marketMakerPhoneNumber());
        builder.append(", fullSecName=").append(fullSecName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
