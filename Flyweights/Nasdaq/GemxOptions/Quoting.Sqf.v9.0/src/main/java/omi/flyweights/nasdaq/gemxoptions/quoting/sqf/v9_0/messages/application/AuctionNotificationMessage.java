package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.AuctionEvent;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.AuctionType;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.ExecFlag;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.InstrumentType;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.OrderCapacity;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.OrderType;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.Side;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.FlexDacLegsEntry;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.FlexDacLegsList;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the AuctionNotificationMessage message from the Quoting protocol.
 *
 * <p>
 * Announces start, update or end of an Auction (Block, Exposure, Flash, Facilitation, Solicitation, PIM) for simple, complex and stock combo instruments. An end of auction notification has all fields after Auction ID zeroed and blanked out. Unsequenced.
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
     * The least length of the message in bytes, with no Flex Dac Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 69;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 9;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 13;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 17;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchedVolume()} starts, from the message's start.
     */
    public static final int MATCHED_VOLUME_OFFSET = 23;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 27;

    /**
     * Where {@link #execFlag()} starts, from the message's start.
     */
    public static final int EXEC_FLAG_OFFSET = 31;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 32;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 33;

    /**
     * Where {@link #occAccount()} starts, from the message's start.
     */
    public static final int OCC_ACCOUNT_OFFSET = 37;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 41;

    /**
     * Where {@link #auctionEvent()} starts, from the message's start.
     */
    public static final int AUCTION_EVENT_OFFSET = 45;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 46;

    /**
     * Where {@link #auctionDuration()} starts, from the message's start.
     */
    public static final int AUCTION_DURATION_OFFSET = 47;

    /**
     * Where {@link #bestResponsePrice()} starts, from the message's start.
     */
    public static final int BEST_RESPONSE_PRICE_OFFSET = 51;

    /**
     * The decimal places of {@link #bestResponsePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_RESPONSE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestResponseSize()} starts, from the message's start.
     */
    public static final int BEST_RESPONSE_SIZE_OFFSET = 55;

    /**
     * Where {@link #numberOfFlexDacLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_FLEX_DAC_LEGS_OFFSET = 68;

    /**
     * Where {@link #flexDacLegs()} starts, from the message's start.
     */
    public static final int FLEX_DAC_LEGS_OFFSET = 69;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final FlexDacLegsList flexDacLegsList = new FlexDacLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionNotificationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Flex Dac Legs entries as {@link #numberOfFlexDacLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = FLEX_DAC_LEGS_OFFSET + (long) numberOfFlexDacLegs() * FlexDacLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * S=Simple Instruments, C=Complex Instruments
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * S=Simple Instruments, C=Complex Instruments
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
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
     * The exchange assigned Auction ID as provided in the Auction Notification message if applicable.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * L=Limit, M=Market, N=Not Disclosed
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * L=Limit, M=Market, N=Not Disclosed
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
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
     * Price at which to sweep
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * For Opening Auction indicates matched volume at the specified price; for all other auction types set to 0
     *
     * @return the value
     */
    public long matchedVolume() {
        return Codec.getIntBE(buffer, offset + MATCHED_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * For Opening Auction the total number of contracts better than Price (includes Orders that cannot be filled); for all other auction types the quantity being auctioned
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 0=None, 1=AON
     *
     * @return the value, or null when the protocol declares none for {@link #execFlagRaw()}
     */
    public ExecFlag execFlag() {
        return ExecFlag.get(execFlagRaw());
    }

    /**
     * 0=None, 1=AON
     *
     * @return the value as it was sent
     */
    public char execFlagRaw() {
        return (char) (buffer.getByte(offset + EXEC_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Capacity Indicator. Not displayed for NOM and NTX Options
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Capacity Indicator. Not displayed for NOM and NTX Options
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Spaces when auction not flagged Attributable
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Spaces when auction not flagged Attributable
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Account number used for clearing give up. 0 when auction not flagged Attributable
     *
     * @return the value
     */
    public long occAccount() {
        return Codec.getIntBE(buffer, offset + OCC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 0 when auction not flagged Attributable
     *
     * @return the value
     */
    public long cmta() {
        return Codec.getIntBE(buffer, offset + CMTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * S=Start, U=Auction Update, E=End of Auction
     *
     * @return the value, or null when the protocol declares none for {@link #auctionEventRaw()}
     */
    public AuctionEvent auctionEvent() {
        return AuctionEvent.get(auctionEventRaw());
    }

    /**
     * S=Start, U=Auction Update, E=End of Auction
     *
     * @return the value as it was sent
     */
    public char auctionEventRaw() {
        return (char) (buffer.getByte(offset + AUCTION_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Auction Type Field
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction Type Field
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Duration of the auction
     *
     * @return the value
     */
    public long auctionDuration() {
        return Codec.getIntBE(buffer, offset + AUCTION_DURATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best response price; 0 if not disclosed
     *
     * @return the raw integer, the value times ten to the power of BEST_RESPONSE_PRICE_DECIMALS
     */
    public int bestResponsePrice() {
        return Codec.getIntBE(buffer, offset + BEST_RESPONSE_PRICE_OFFSET);
    }

    /**
     * Aggregated quantity at best response price; 0 if not disclosed
     *
     * @return the value
     */
    public long bestResponseSize() {
        return Codec.getIntBE(buffer, offset + BEST_RESPONSE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * To be used in future to support Delta-Adjusted at Close functionality on Flex.
     *
     * @return the value
     */
    public short numberOfFlexDacLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_FLEX_DAC_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Auction Notification leg definitions, to be used in future to support Delta-Adjusted at Close functionality on Flex
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfFlexDacLegs()} counts
     */
    public FlexDacLegsList flexDacLegs() {
        return flexDacLegsList.wrap(buffer, offset + FLEX_DAC_LEGS_OFFSET, (int) numberOfFlexDacLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", auctionId=").append(auctionId());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", matchedVolume=").append(matchedVolume());
        builder.append(", volume=").append(volume());
        ExecFlag execFlag = execFlag();
        if (execFlag == null) {
            builder.append(", execFlag=").append(execFlagRaw());
        }
        else {
            builder.append(", execFlag=").append(execFlag.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        builder.append(", firmId=").append(firmId());
        builder.append(", occAccount=").append(occAccount());
        builder.append(", cmta=").append(cmta());
        AuctionEvent auctionEvent = auctionEvent();
        if (auctionEvent == null) {
            builder.append(", auctionEvent=").append(auctionEventRaw());
        }
        else {
            builder.append(", auctionEvent=").append(auctionEvent.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionDuration=").append(auctionDuration());
        builder.append(", bestResponsePrice=").append(bestResponsePrice());
        builder.append(", bestResponseSize=").append(bestResponseSize());
        builder.append(", numberOfFlexDacLegs=").append(numberOfFlexDacLegs());
        builder.append(", flexDacLegs=[");
        FlexDacLegsList entries = flexDacLegs();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
