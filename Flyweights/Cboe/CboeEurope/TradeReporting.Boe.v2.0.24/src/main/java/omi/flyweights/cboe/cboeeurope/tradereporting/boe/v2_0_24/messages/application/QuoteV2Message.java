package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_24.messages.application;

import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_24.enums.IdSource;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_24.types.Codec;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_24.types.Flyweight;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_24.types.Message;
import omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_24.types.TextView;

/**
 * Represents the QuoteV2Message message from the TradeReporting protocol.
 *
 * <p>
 * Quote V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 21;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #numberOfQuoteV2Bitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_QUOTE_V2_BITFIELDS_OFFSET = 20;

    /**
     * Where {@link #quoteV2Bitfield()} starts, from the message's start.
     */
    public static final int QUOTE_V2_BITFIELD_OFFSET = 21;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 4;

    private final TextView quoteIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteV2Message() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasQuoteV2Bitfield()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbol()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCurrency()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasIdSource()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityId()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityExchange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasBidPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasBidSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOfferPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOfferSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to QuoteID (117) in Cboe FIX. Mandatory unique ID chosen by client for a Quote or QuoteCancel. 18 characters or less. Characters in ASCII range 33–126 are allowed, except for comma, semi- colon, and pipe. Please note that the last two bytes are for inter- nal use. Note: Cboe only enforces the uniqueness of QuoteID values among currently live quotes. However, we strongly recommend that you keep your QuoteID values day unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteId() {
        return quoteIdView.wrap(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfQuoteV2Bitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_QUOTE_V2_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #quoteV2Bitfield()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasQuoteV2Bitfield() {
        return numberOfQuoteV2Bitfields() >= 1L;
    }

    /**
     * BitSet QuoteV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasQuoteV2Bitfield()} says it is not on the wire
     */
    public byte quoteV2Bitfield() {
        if (!hasQuoteV2Bitfield()) {
            throw new IllegalStateException("Quote V 2 Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + QUOTE_V2_BITFIELD_OFFSET);
    }

    /**
     * Quote V 2 Bitfield 1 Symbol
     *
     * @return bit 0 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1Symbol() {
        return (quoteV2Bitfield() & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Currency
     *
     * @return bit 1 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1Currency() {
        return ((quoteV2Bitfield() >>> 1) & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Id Source
     *
     * @return bit 2 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1IdSource() {
        return ((quoteV2Bitfield() >>> 2) & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Security Id
     *
     * @return bit 3 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1SecurityId() {
        return ((quoteV2Bitfield() >>> 3) & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Security Exchange
     *
     * @return bit 4 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1SecurityExchange() {
        return ((quoteV2Bitfield() >>> 4) & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Bid
     *
     * @return bit 5 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1Bid() {
        return ((quoteV2Bitfield() >>> 5) & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Offer
     *
     * @return bit 6 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1Offer() {
        return ((quoteV2Bitfield() >>> 6) & 1L) != 0L;
    }

    /**
     * Quote V 2 Bitfield 1 Clearing Firm
     *
     * @return bit 7 of {@link #quoteV2Bitfield()}
     */
    public boolean quoteV2BitfieldQuoteV2Bitfield1ClearingFirm() {
        return ((quoteV2Bitfield() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1Symbol());
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public TextView symbol() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return symbolView.wrap(buffer, offset + offsetOfSymbol());
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public long symbolRaw() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbol());
    }

    private int offsetOfSymbol() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0);
    }

    /**
     * Gets whether {@link #currency()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCurrency() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1Currency());
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public TextView currency() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return currencyView.wrap(buffer, offset + offsetOfCurrency());
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public long currencyRaw() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfCurrency());
    }

    private int offsetOfCurrency() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1IdSource());
    }

    /**
     * Id Source
     *
     * @return the value, or null when the protocol declares none for {@link #idSourceRaw()}
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public IdSource idSource() {
        return IdSource.get(idSourceRaw());
    }

    /**
     * Id Source
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSourceRaw() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1SecurityId());
    }

    /**
     * Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityId()} says it is not on the wire
     */
    public TextView securityId() {
        if (!hasSecurityId()) {
            throw new IllegalStateException("Security Id is not on the wire");
        }
        return securityIdView.wrap(buffer, offset + offsetOfSecurityId());
    }

    private int offsetOfSecurityId() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #securityExchange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityExchange() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1SecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public TextView securityExchange() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return securityExchangeView.wrap(buffer, offset + offsetOfSecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public long securityExchangeRaw() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfSecurityExchange()) & 0xFFFFFFFFL);
    }

    private int offsetOfSecurityExchange() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #bidPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBidPx() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1Bid());
    }

    /**
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasBidPx()} says it is not on the wire
     */
    public long bidPx() {
        if (!hasBidPx()) {
            throw new IllegalStateException("Bid Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfBidPx());
    }

    private int offsetOfBidPx() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #bidSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBidSize() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1Bid());
    }

    /**
     * Bid Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasBidSize()} says it is not on the wire
     */
    public long bidSize() {
        if (!hasBidSize()) {
            throw new IllegalStateException("Bid Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfBidSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfBidSize() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasBidPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #offerPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOfferPx() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1Offer());
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasOfferPx()} says it is not on the wire
     */
    public long offerPx() {
        if (!hasOfferPx()) {
            throw new IllegalStateException("Offer Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfOfferPx());
    }

    private int offsetOfOfferPx() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasBidPx() ? 8 : 0) + (hasBidSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #offerSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOfferSize() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1Offer());
    }

    /**
     * Offer Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOfferSize()} says it is not on the wire
     */
    public long offerSize() {
        if (!hasOfferSize()) {
            throw new IllegalStateException("Offer Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOfferSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfOfferSize() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasBidPx() ? 8 : 0) + (hasBidSize() ? 4 : 0) + (hasOfferPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfQuoteV2Bitfields() >= 1L) && (hasQuoteV2Bitfield() && quoteV2BitfieldQuoteV2Bitfield1ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 21 + (hasQuoteV2Bitfield() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasBidPx() ? 8 : 0) + (hasBidSize() ? 4 : 0) + (hasOfferPx() ? 8 : 0) + (hasOfferSize() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteId=").append(quoteId());
        builder.append(", numberOfQuoteV2Bitfields=").append(numberOfQuoteV2Bitfields());
        if (hasQuoteV2Bitfield()) {
            builder.append(", quoteV2Bitfield=").append(quoteV2Bitfield());
        }
        if (hasSymbol()) {
            builder.append(", symbol=").append(symbol());
        }
        if (hasCurrency()) {
            builder.append(", currency=").append(currency());
        }
        if (hasIdSource()) {
            IdSource idSource = idSource();
            if (idSource == null) {
                builder.append(", idSource=").append(idSourceRaw());
            }
            else {
                builder.append(", idSource=").append(idSource.name());
            }
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasSecurityExchange()) {
            builder.append(", securityExchange=").append(securityExchange());
        }
        if (hasBidPx()) {
            builder.append(", bidPx=").append(bidPx());
        }
        if (hasBidSize()) {
            builder.append(", bidSize=").append(bidSize());
        }
        if (hasOfferPx()) {
            builder.append(", offerPx=").append(offerPx());
        }
        if (hasOfferSize()) {
            builder.append(", offerSize=").append(offerSize());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
