package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.AuctionDurationField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.AuctionEventField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.AuctionIdField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.AuctionTypeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.BestResponsePriceField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.BestResponseSizeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.CmtaField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.ExecFlagField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.FirmIdField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.InstrumentIdField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.InstrumentTypeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.MatchedVolumeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.NanosecondsField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.NumberOfFlexDacLegsField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.OccAccountField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.OrderCapacityField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.OrderTypeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.PriceField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.SecondsField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.SideField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.fields.VolumeField;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.FlexDacLegsEntry;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.groups.FlexDacLegsList;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.nasdaq.gemxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * Represents the AuctionNotificationMessage message from the Quoting protocol.
 *
 * <p>Announces start, update or end of an Auction (Block, Exposure, Flash, Facilitation, Solicitation, PIM) for simple, complex and stock combo instruments. An end of auction notification has all fields after Auction ID zeroed and blanked out. Unsequenced.</p>
 */
public final class AuctionNotificationMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 69;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Auction Notification Message";

    /**
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     */
    private final SecondsField seconds = new SecondsField();

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * S=Simple Instruments, C=Complex Instruments
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Simple Instrument ID
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * The exchange assigned Auction ID as provided in the Auction Notification message if applicable.
     */
    private final AuctionIdField auctionId = new AuctionIdField();

    /**
     * L=Limit, M=Market, N=Not Disclosed
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * B=Buy side sweep, S=Sell side sweep
     */
    private final SideField side = new SideField();

    /**
     * Price at which to sweep
     */
    private final PriceField price = new PriceField();

    /**
     * For Opening Auction indicates matched volume at the specified price; for all other auction types set to 0
     */
    private final MatchedVolumeField matchedVolume = new MatchedVolumeField();

    /**
     * For Opening Auction the total number of contracts better than Price (includes Orders that cannot be filled); for all other auction types the quantity being auctioned
     */
    private final VolumeField volume = new VolumeField();

    /**
     * 0=None, 1=AON
     */
    private final ExecFlagField execFlag = new ExecFlagField();

    /**
     * Capacity Indicator. Not displayed for NOM and NTX Options
     */
    private final OrderCapacityField orderCapacity = new OrderCapacityField();

    /**
     * Spaces when auction not flagged Attributable
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * Account number used for clearing give up. 0 when auction not flagged Attributable
     */
    private final OccAccountField occAccount = new OccAccountField();

    /**
     * 0 when auction not flagged Attributable
     */
    private final CmtaField cmta = new CmtaField();

    /**
     * S=Start, U=Auction Update, E=End of Auction
     */
    private final AuctionEventField auctionEvent = new AuctionEventField();

    /**
     * Auction Type Field
     */
    private final AuctionTypeField auctionType = new AuctionTypeField();

    /**
     * Duration of the auction
     */
    private final AuctionDurationField auctionDuration = new AuctionDurationField();

    /**
     * Best response price; 0 if not disclosed
     */
    private final BestResponsePriceField bestResponsePrice = new BestResponsePriceField();

    /**
     * Aggregated quantity at best response price; 0 if not disclosed
     */
    private final BestResponseSizeField bestResponseSize = new BestResponseSizeField();

    /**
     * To be used in future to support Delta-Adjusted at Close functionality on Flex.
     */
    private final NumberOfFlexDacLegsField numberOfFlexDacLegs = new NumberOfFlexDacLegsField();

    /**
     * Auction Notification leg definitions, to be used in future to support Delta-Adjusted at Close functionality on Flex
     */
    private final FlexDacLegsList flexDacLegs = new FlexDacLegsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(seconds, nanoseconds, instrumentType, instrumentId, auctionId, orderType, side, price, matchedVolume, volume, execFlag, orderCapacity, firmId, occAccount, cmta, auctionEvent, auctionType, auctionDuration, bestResponsePrice, bestResponseSize, numberOfFlexDacLegs);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     *
     * @return the Seconds field
     */
    public SecondsField seconds() {
        return seconds;
    }

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * S=Simple Instruments, C=Complex Instruments
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
    }

    /**
     * Simple Instrument ID
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * The exchange assigned Auction ID as provided in the Auction Notification message if applicable.
     *
     * @return the AuctionId field
     */
    public AuctionIdField auctionId() {
        return auctionId;
    }

    /**
     * L=Limit, M=Market, N=Not Disclosed
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * B=Buy side sweep, S=Sell side sweep
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Price at which to sweep
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * For Opening Auction indicates matched volume at the specified price; for all other auction types set to 0
     *
     * @return the MatchedVolume field
     */
    public MatchedVolumeField matchedVolume() {
        return matchedVolume;
    }

    /**
     * For Opening Auction the total number of contracts better than Price (includes Orders that cannot be filled); for all other auction types the quantity being auctioned
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * 0=None, 1=AON
     *
     * @return the ExecFlag field
     */
    public ExecFlagField execFlag() {
        return execFlag;
    }

    /**
     * Capacity Indicator. Not displayed for NOM and NTX Options
     *
     * @return the OrderCapacity field
     */
    public OrderCapacityField orderCapacity() {
        return orderCapacity;
    }

    /**
     * Spaces when auction not flagged Attributable
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * Account number used for clearing give up. 0 when auction not flagged Attributable
     *
     * @return the OccAccount field
     */
    public OccAccountField occAccount() {
        return occAccount;
    }

    /**
     * 0 when auction not flagged Attributable
     *
     * @return the Cmta field
     */
    public CmtaField cmta() {
        return cmta;
    }

    /**
     * S=Start, U=Auction Update, E=End of Auction
     *
     * @return the AuctionEvent field
     */
    public AuctionEventField auctionEvent() {
        return auctionEvent;
    }

    /**
     * Auction Type Field
     *
     * @return the AuctionType field
     */
    public AuctionTypeField auctionType() {
        return auctionType;
    }

    /**
     * Duration of the auction
     *
     * @return the AuctionDuration field
     */
    public AuctionDurationField auctionDuration() {
        return auctionDuration;
    }

    /**
     * Best response price; 0 if not disclosed
     *
     * @return the BestResponsePrice field
     */
    public BestResponsePriceField bestResponsePrice() {
        return bestResponsePrice;
    }

    /**
     * Aggregated quantity at best response price; 0 if not disclosed
     *
     * @return the BestResponseSize field
     */
    public BestResponseSizeField bestResponseSize() {
        return bestResponseSize;
    }

    /**
     * To be used in future to support Delta-Adjusted at Close functionality on Flex.
     *
     * @return the NumberOfFlexDacLegs field
     */
    public NumberOfFlexDacLegsField numberOfFlexDacLegs() {
        return numberOfFlexDacLegs;
    }

    /**
     * Auction Notification leg definitions, to be used in future to support Delta-Adjusted at Close functionality on Flex
     *
     * <p>Encode writes this list's size to the NumberOfFlexDacLegs field.</p>
     *
     * @return the FlexDacLegs entries
     */
    public FlexDacLegsList flexDacLegs() {
        return flexDacLegs;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + flexDacLegs.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 4;
        cursor += 4;
        cursor += 1;
        cursor += 4;
        cursor += 4;
        cursor += 1;
        cursor += 1;
        cursor += 4;
        cursor += 4;
        cursor += 4;
        cursor += 1;
        cursor += 1;
        cursor += 4;
        cursor += 4;
        cursor += 4;
        cursor += 1;
        cursor += 1;
        cursor += 4;
        cursor += 4;
        cursor += 4;
        runs.add(cursor).add(9);
        cursor += 9;
        cursor += 1;
        cursor = flexDacLegs.padding(runs, cursor);
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!seconds.parse(data, cursor)) {
            return false;
        }
        cursor += SecondsField.BYTE_LENGTH;
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!instrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!auctionId.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!matchedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MatchedVolumeField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!execFlag.parse(data, cursor)) {
            return false;
        }
        cursor += ExecFlagField.BYTE_LENGTH;
        if (!orderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCapacityField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!occAccount.parse(data, cursor)) {
            return false;
        }
        cursor += OccAccountField.BYTE_LENGTH;
        if (!cmta.parse(data, cursor)) {
            return false;
        }
        cursor += CmtaField.BYTE_LENGTH;
        if (!auctionEvent.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionEventField.BYTE_LENGTH;
        if (!auctionType.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionTypeField.BYTE_LENGTH;
        if (!auctionDuration.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionDurationField.BYTE_LENGTH;
        if (!bestResponsePrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestResponsePriceField.BYTE_LENGTH;
        if (!bestResponseSize.parse(data, cursor)) {
            return false;
        }
        cursor += BestResponseSizeField.BYTE_LENGTH;
        cursor += 9; // padding
        if (!numberOfFlexDacLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfFlexDacLegsField.BYTE_LENGTH;
        if (!flexDacLegs.parse(data, cursor, end, numberOfFlexDacLegs.value())) {
            return false;
        }
        cursor += flexDacLegs.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (flexDacLegs.size() > 255) {
            throw new IllegalStateException("flexDacLegs holds " + flexDacLegs.size() + " entries, more than its count field can state");
        }
        numberOfFlexDacLegs.value((short) flexDacLegs.size());
        int cursor = offset;
        cursor = seconds.encode(data, cursor);
        cursor = nanoseconds.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = auctionId.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = matchedVolume.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = execFlag.encode(data, cursor);
        cursor = orderCapacity.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = occAccount.encode(data, cursor);
        cursor = cmta.encode(data, cursor);
        cursor = auctionEvent.encode(data, cursor);
        cursor = auctionType.encode(data, cursor);
        cursor = auctionDuration.encode(data, cursor);
        cursor = bestResponsePrice.encode(data, cursor);
        cursor = bestResponseSize.encode(data, cursor);
        if (buffer != null && buffer.length >= 68) {
            System.arraycopy(buffer, 59, data, cursor, 9); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 9, (byte) 0); // padding
        }
        cursor += 9;
        cursor = numberOfFlexDacLegs.encode(data, cursor);
        cursor = flexDacLegs.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        flexDacLegs.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfFlexDacLegs && !field.isRecognized()) {
                return false;
            }
        }
        return flexDacLegs.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfFlexDacLegs && !field.isValid()) {
                return false;
            }
        }
        if (!flexDacLegs.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!seconds.isDecoded()) {
            return Optional.of(seconds);
        }
        if (!nanoseconds.isDecoded()) {
            return Optional.of(nanoseconds);
        }
        if (!instrumentType.isDecoded()) {
            return Optional.of(instrumentType);
        }
        if (!instrumentId.isDecoded()) {
            return Optional.of(instrumentId);
        }
        if (!auctionId.isDecoded()) {
            return Optional.of(auctionId);
        }
        if (!orderType.isDecoded()) {
            return Optional.of(orderType);
        }
        if (!side.isDecoded()) {
            return Optional.of(side);
        }
        if (!price.isDecoded()) {
            return Optional.of(price);
        }
        if (!matchedVolume.isDecoded()) {
            return Optional.of(matchedVolume);
        }
        if (!volume.isDecoded()) {
            return Optional.of(volume);
        }
        if (!execFlag.isDecoded()) {
            return Optional.of(execFlag);
        }
        if (!orderCapacity.isDecoded()) {
            return Optional.of(orderCapacity);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!occAccount.isDecoded()) {
            return Optional.of(occAccount);
        }
        if (!cmta.isDecoded()) {
            return Optional.of(cmta);
        }
        if (!auctionEvent.isDecoded()) {
            return Optional.of(auctionEvent);
        }
        if (!auctionType.isDecoded()) {
            return Optional.of(auctionType);
        }
        if (!auctionDuration.isDecoded()) {
            return Optional.of(auctionDuration);
        }
        if (!bestResponsePrice.isDecoded()) {
            return Optional.of(bestResponsePrice);
        }
        if (!bestResponseSize.isDecoded()) {
            return Optional.of(bestResponseSize);
        }
        if (!numberOfFlexDacLegs.isDecoded()) {
            return Optional.of(numberOfFlexDacLegs);
        }
        if (!flexDacLegs.isDecoded()) {
            return Optional.of(flexDacLegs.failedEntry().flatMap(FlexDacLegsEntry::failedAt).orElse(numberOfFlexDacLegs));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "Seconds" -> Optional.of(seconds);
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "InstrumentType" -> Optional.of(instrumentType);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "AuctionId" -> Optional.of(auctionId);
            case "OrderType" -> Optional.of(orderType);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "MatchedVolume" -> Optional.of(matchedVolume);
            case "Volume" -> Optional.of(volume);
            case "ExecFlag" -> Optional.of(execFlag);
            case "OrderCapacity" -> Optional.of(orderCapacity);
            case "FirmId" -> Optional.of(firmId);
            case "OccAccount" -> Optional.of(occAccount);
            case "Cmta" -> Optional.of(cmta);
            case "AuctionEvent" -> Optional.of(auctionEvent);
            case "AuctionType" -> Optional.of(auctionType);
            case "AuctionDuration" -> Optional.of(auctionDuration);
            case "BestResponsePrice" -> Optional.of(bestResponsePrice);
            case "BestResponseSize" -> Optional.of(bestResponseSize);
            case "NumberOfFlexDacLegs" -> Optional.of(numberOfFlexDacLegs);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AuctionNotificationMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(flexDacLegs.diffFields(message.flexDacLegs));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            flexDacLegs.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        flexDacLegs.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuctionNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && flexDacLegs.equals(message.flexDacLegs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, flexDacLegs);
    }
}
