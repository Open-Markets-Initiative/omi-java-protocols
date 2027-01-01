package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.messages.application;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.AuctionSide;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.AuctionType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.CustomerFirmIndicator;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OptionType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Message;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.TextView;

/**
 * Represents the AuctionNotificationMessage message from the Orders protocol.
 *
 * <p>
 * When a symbol goes into an auction, an Auction Notification Message is sent. Also if any auction parameters change during the auction, size for example, a new Auction Notification message will be sent for that symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 8;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 17;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the message's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 23;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 24;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #auctionSide()} starts, from the message's start.
     */
    public static final int AUCTION_SIDE_OFFSET = 33;

    /**
     * Where {@link #matchedVolume()} starts, from the message's start.
     */
    public static final int MATCHED_VOLUME_OFFSET = 34;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 38;

    /**
     * Where {@link #customerFirmIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_FIRM_INDICATOR_OFFSET = 42;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 43;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionNotificationMessage() {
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
     * Seconds portion of the timestamp
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX Option ID assigned daily, valid for the trading day
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the option symbol (security symbol) post-symbology rollout. Denotes the root portion of the OPRA symbol pre-symbology rollout
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes the option symbol (security symbol) post-symbology rollout. Denotes the root portion of the OPRA symbol pre-symbology rollout
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration Year, Month and Day Bitfield
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short expiration() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * Day bits
     *
     * @return bits 0 through 4 of {@link #expiration()}
     */
    public int expirationDay() {
        return (int) (expiration() & 0x1FL);
    }

    /**
     * Month bits
     *
     * @return bits 5 through 8 of {@link #expiration()}
     */
    public int expirationMonth() {
        return (int) ((expiration() >>> 5) & 0xFL);
    }

    /**
     * Year bits
     *
     * @return bits 9 through 15 of {@link #expiration()}
     */
    public int expirationYear() {
        return (int) ((expiration() >>> 9) & 0x7FL);
    }

    /**
     * Denotes the explicit strike price of the option. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of EXPLICIT_STRIKE_PRICE_DECIMALS
     */
    public long explicitStrikePrice() {
        return Codec.getIntBE(buffer, offset + EXPLICIT_STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Uniquely identifies the Auction for the trading day. Presently the Auction ID will be zero for non-PIXL auctions.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of Auction:
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of Auction:
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price at which auction is started. For PIXL auctions, price is zero. The price at which an exposed order is available for execution.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the side of the auction:
     *
     * @return the value, or null when the protocol declares none for {@link #auctionSideRaw()}
     */
    public AuctionSide auctionSide() {
        return AuctionSide.get(auctionSideRaw());
    }

    /**
     * Indicates the side of the auction:
     *
     * @return the value as it was sent
     */
    public char auctionSideRaw() {
        return (char) (buffer.getByte(offset + AUCTION_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Volume that can be traded at Price. For Order Exposure, Matched Volume is zero
     *
     * @return the value
     */
    public long matchedVolume() {
        return Codec.getIntBE(buffer, offset + MATCHED_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of contracts better than Price (includes Orders that cannot be filled). The Exposed Order size.
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether this is a Customer/Firm
     *
     * @return the value, or null when the protocol declares none for {@link #customerFirmIndicatorRaw()}
     */
    public CustomerFirmIndicator customerFirmIndicator() {
        return CustomerFirmIndicator.get(customerFirmIndicatorRaw());
    }

    /**
     * Indicates whether this is a Customer/Firm
     *
     * @return the value as it was sent
     */
    public char customerFirmIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_FIRM_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public int reserved() {
        return (int) Codec.getUnsigned3BE(buffer, offset + RESERVED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expiration=").append(expiration());
        builder.append(", explicitStrikePrice=").append(explicitStrikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", auctionId=").append(auctionId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", price=").append(price());
        AuctionSide auctionSide = auctionSide();
        if (auctionSide == null) {
            builder.append(", auctionSide=").append(auctionSideRaw());
        }
        else {
            builder.append(", auctionSide=").append(auctionSide.name());
        }
        builder.append(", matchedVolume=").append(matchedVolume());
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        CustomerFirmIndicator customerFirmIndicator = customerFirmIndicator();
        if (customerFirmIndicator == null) {
            builder.append(", customerFirmIndicator=").append(customerFirmIndicatorRaw());
        }
        else {
            builder.append(", customerFirmIndicator=").append(customerFirmIndicator.name());
        }
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
