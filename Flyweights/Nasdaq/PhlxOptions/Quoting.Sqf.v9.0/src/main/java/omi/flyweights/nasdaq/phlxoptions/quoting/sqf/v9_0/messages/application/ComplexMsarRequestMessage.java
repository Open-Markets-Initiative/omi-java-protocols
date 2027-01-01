package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums.DebitCredit;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums.MsarType;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums.PriceProtection;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the ComplexMsarRequestMessage message from the Quoting protocol.
 *
 * <p>
 * MSAR request for a complex instrument. Price cannot be negative; the Debit/Credit indicator gives the sign.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexMsarRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Msar Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 0;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 12;

    /**
     * Where {@link #msarType()} starts, from the message's start.
     */
    public static final int MSAR_TYPE_OFFSET = 16;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 25;

    /**
     * Where {@link #debitCredit()} starts, from the message's start.
     */
    public static final int DEBIT_CREDIT_OFFSET = 26;

    /**
     * Where {@link #contracts()} starts, from the message's start.
     */
    public static final int CONTRACTS_OFFSET = 27;

    /**
     * Where {@link #priceProtection()} starts, from the message's start.
     */
    public static final int PRICE_PROTECTION_OFFSET = 31;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexMsarRequestMessage() {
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
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageId() {
        return Codec.getLongBE(buffer, offset + MESSAGE_ID_OFFSET);
    }

    /**
     * Simple Instrument ID
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A=Auction Response, M=SQF Market Sweep
     *
     * @return the value, or null when the protocol declares none for {@link #msarTypeRaw()}
     */
    public MsarType msarType() {
        return MsarType.get(msarTypeRaw());
    }

    /**
     * A=Auction Response, M=SQF Market Sweep
     *
     * @return the value as it was sent
     */
    public char msarTypeRaw() {
        return (char) (buffer.getByte(offset + MSAR_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The exchange assigned Auction ID as provided in the Auction Notification message if applicable.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which to sweep
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * B=Buy side sweep, S=Sell side sweep
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy side sweep, S=Sell side sweep
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the specified sweep price is debit or credit: D=Sweep Price is Debit, C=Sweep Price is Credit, space=Sweep Price is 0.0
     *
     * @return the value, or null when the protocol declares none for {@link #debitCreditRaw()}
     */
    public DebitCredit debitCredit() {
        return DebitCredit.get(debitCreditRaw());
    }

    /**
     * Indicates whether the specified sweep price is debit or credit: D=Sweep Price is Debit, C=Sweep Price is Credit, space=Sweep Price is 0.0
     *
     * @return the value as it was sent
     */
    public char debitCreditRaw() {
        return (char) (buffer.getByte(offset + DEBIT_CREDIT_OFFSET) & 0xFF);
    }

    /**
     * Volume of contracts to sweep
     *
     * @return the value
     */
    public long contracts() {
        return Codec.getIntBE(buffer, offset + CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * L=Local Market, N=National Market
     *
     * @return the value, or null when the protocol declares none for {@link #priceProtectionRaw()}
     */
    public PriceProtection priceProtection() {
        return PriceProtection.get(priceProtectionRaw());
    }

    /**
     * L=Local Market, N=National Market
     *
     * @return the value as it was sent
     */
    public char priceProtectionRaw() {
        return (char) (buffer.getByte(offset + PRICE_PROTECTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("badge=").append(badge());
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        builder.append(", instrumentId=").append(instrumentId());
        MsarType msarType = msarType();
        if (msarType == null) {
            builder.append(", msarType=").append(msarTypeRaw());
        }
        else {
            builder.append(", msarType=").append(msarType.name());
        }
        builder.append(", auctionId=").append(auctionId());
        builder.append(", price=").append(price());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        DebitCredit debitCredit = debitCredit();
        if (debitCredit == null) {
            builder.append(", debitCredit=").append(debitCreditRaw());
        }
        else {
            builder.append(", debitCredit=").append(debitCredit.name());
        }
        builder.append(", contracts=").append(contracts());
        PriceProtection priceProtection = priceProtection();
        if (priceProtection == null) {
            builder.append(", priceProtection=").append(priceProtectionRaw());
        }
        else {
            builder.append(", priceProtection=").append(priceProtection.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
