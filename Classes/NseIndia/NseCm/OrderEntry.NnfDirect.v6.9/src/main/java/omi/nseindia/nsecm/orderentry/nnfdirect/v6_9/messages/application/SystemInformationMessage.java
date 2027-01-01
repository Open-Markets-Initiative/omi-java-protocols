package omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.AuctionField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BoardLotQuantityField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.CallAuction1Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.CallAuction2Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.CompetitorPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.DefaultSettlementPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.DisclosedQuantityPercentAllowedField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.MarketIndexField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.MaximumGtcDaysField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.NormalField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OddlotField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SecondDefaultSettlementPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SolicitorPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.SpotField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.TerminalIdleTimeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ThirdDefaultSettlementPeriodField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.TickSizeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.VolumeFreezePercentField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.WarningPercentField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.structs.SecurityEligibleIndicators;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.PrintOptions;

/**
 * Represents the SystemInformationMessage message from the OrderEntry protocol.
 *
 * <p>Sent as SYSTEM_INFORMATION_OUT, PARTIAL_SYSTEM_INFORMATION</p>
 */
public final class SystemInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * This message's declared name.
     */
    public static final String NAME = "System Information Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 30, 2, 45, 1, 48, 6 };

    /**
     * Normal
     */
    private final NormalField normal = new NormalField();

    /**
     * Oddlot
     */
    private final OddlotField oddlot = new OddlotField();

    /**
     * Spot
     */
    private final SpotField spot = new SpotField();

    /**
     * Market ATO output, set if Market order, value of order price returned is ‘0’
     */
    private final AuctionField auction = new AuctionField();

    /**
     * 11 Call auction1 market 219
     */
    private final CallAuction1Field callAuction1 = new CallAuction1Field();

    /**
     * 12 Call auction2 market
     */
    private final CallAuction2Field callAuction2 = new CallAuction2Field();

    /**
     * This field contains the current market index
     */
    private final MarketIndexField marketIndex = new MarketIndexField();

    /**
     * Default Settlement Period
     */
    private final DefaultSettlementPeriodField defaultSettlementPeriod = new DefaultSettlementPeriodField();

    /**
     * Default Settlement Period
     */
    private final SecondDefaultSettlementPeriodField secondDefaultSettlementPeriod = new SecondDefaultSettlementPeriodField();

    /**
     * Default Settlement Period
     */
    private final ThirdDefaultSettlementPeriodField thirdDefaultSettlementPeriod = new ThirdDefaultSettlementPeriodField();

    /**
     * This field contains the default competitor period for auction
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * This field contains the default solicitor period for auction
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * This field contains the warning percentage
     */
    private final WarningPercentField warningPercent = new WarningPercentField();

    /**
     * This field contains the volume freeze percentage
     */
    private final VolumeFreezePercentField volumeFreezePercent = new VolumeFreezePercentField();

    /**
     * This field contains the idle time of the TWS terminal
     */
    private final TerminalIdleTimeField terminalIdleTime = new TerminalIdleTimeField();

    /**
     * This field contains the board lot quantity
     */
    private final BoardLotQuantityField boardLotQuantity = new BoardLotQuantityField();

    /**
     * This field contains the Tick size
     */
    private final TickSizeField tickSize = new TickSizeField();

    /**
     * Maximum Gtc Days
     */
    private final MaximumGtcDaysField maximumGtcDays = new MaximumGtcDaysField();

    /**
     * Disclosed Quantity Percent Allowed
     */
    private final DisclosedQuantityPercentAllowedField disclosedQuantityPercentAllowed = new DisclosedQuantityPercentAllowedField();

    /**
     * SECURITY ELIGIBLE INDICATORS
     */
    private final SecurityEligibleIndicators securityEligibleIndicators = new SecurityEligibleIndicators();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(normal), List.<Field>of(oddlot), List.<Field>of(spot), List.<Field>of(auction), List.<Field>of(callAuction1), List.<Field>of(callAuction2), List.<Field>of(marketIndex), List.<Field>of(defaultSettlementPeriod), List.<Field>of(secondDefaultSettlementPeriod), List.<Field>of(thirdDefaultSettlementPeriod), List.<Field>of(competitorPeriod), List.<Field>of(solicitorPeriod), List.<Field>of(warningPercent), List.<Field>of(volumeFreezePercent), List.<Field>of(terminalIdleTime), List.<Field>of(boardLotQuantity), List.<Field>of(tickSize), List.<Field>of(maximumGtcDays), securityEligibleIndicators.fields(), List.<Field>of(disclosedQuantityPercentAllowed)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Normal
     *
     * @return the Normal field
     */
    public NormalField normal() {
        return normal;
    }

    /**
     * Oddlot
     *
     * @return the Oddlot field
     */
    public OddlotField oddlot() {
        return oddlot;
    }

    /**
     * Spot
     *
     * @return the Spot field
     */
    public SpotField spot() {
        return spot;
    }

    /**
     * Market ATO output, set if Market order, value of order price returned is ‘0’
     *
     * @return the Auction field
     */
    public AuctionField auction() {
        return auction;
    }

    /**
     * 11 Call auction1 market 219
     *
     * @return the CallAuction1 field
     */
    public CallAuction1Field callAuction1() {
        return callAuction1;
    }

    /**
     * 12 Call auction2 market
     *
     * @return the CallAuction2 field
     */
    public CallAuction2Field callAuction2() {
        return callAuction2;
    }

    /**
     * This field contains the current market index
     *
     * @return the MarketIndex field
     */
    public MarketIndexField marketIndex() {
        return marketIndex;
    }

    /**
     * Default Settlement Period
     *
     * @return the DefaultSettlementPeriod field
     */
    public DefaultSettlementPeriodField defaultSettlementPeriod() {
        return defaultSettlementPeriod;
    }

    /**
     * Default Settlement Period
     *
     * @return the SecondDefaultSettlementPeriod field
     */
    public SecondDefaultSettlementPeriodField secondDefaultSettlementPeriod() {
        return secondDefaultSettlementPeriod;
    }

    /**
     * Default Settlement Period
     *
     * @return the ThirdDefaultSettlementPeriod field
     */
    public ThirdDefaultSettlementPeriodField thirdDefaultSettlementPeriod() {
        return thirdDefaultSettlementPeriod;
    }

    /**
     * This field contains the default competitor period for auction
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * This field contains the default solicitor period for auction
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * This field contains the warning percentage
     *
     * @return the WarningPercent field
     */
    public WarningPercentField warningPercent() {
        return warningPercent;
    }

    /**
     * This field contains the volume freeze percentage
     *
     * @return the VolumeFreezePercent field
     */
    public VolumeFreezePercentField volumeFreezePercent() {
        return volumeFreezePercent;
    }

    /**
     * This field contains the idle time of the TWS terminal
     *
     * @return the TerminalIdleTime field
     */
    public TerminalIdleTimeField terminalIdleTime() {
        return terminalIdleTime;
    }

    /**
     * This field contains the board lot quantity
     *
     * @return the BoardLotQuantity field
     */
    public BoardLotQuantityField boardLotQuantity() {
        return boardLotQuantity;
    }

    /**
     * This field contains the Tick size
     *
     * @return the TickSize field
     */
    public TickSizeField tickSize() {
        return tickSize;
    }

    /**
     * Maximum Gtc Days
     *
     * @return the MaximumGtcDays field
     */
    public MaximumGtcDaysField maximumGtcDays() {
        return maximumGtcDays;
    }

    /**
     * Disclosed Quantity Percent Allowed
     *
     * @return the DisclosedQuantityPercentAllowed field
     */
    public DisclosedQuantityPercentAllowedField disclosedQuantityPercentAllowed() {
        return disclosedQuantityPercentAllowed;
    }

    /**
     * SECURITY ELIGIBLE INDICATORS
     *
     * @return the SecurityEligibleIndicators record
     */
    public SecurityEligibleIndicators securityEligibleIndicators() {
        return securityEligibleIndicators;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!normal.parse(data, cursor)) {
            return false;
        }
        cursor += NormalField.BYTE_LENGTH;
        if (!oddlot.parse(data, cursor)) {
            return false;
        }
        cursor += OddlotField.BYTE_LENGTH;
        if (!spot.parse(data, cursor)) {
            return false;
        }
        cursor += SpotField.BYTE_LENGTH;
        if (!auction.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionField.BYTE_LENGTH;
        if (!callAuction1.parse(data, cursor)) {
            return false;
        }
        cursor += CallAuction1Field.BYTE_LENGTH;
        if (!callAuction2.parse(data, cursor)) {
            return false;
        }
        cursor += CallAuction2Field.BYTE_LENGTH;
        if (!marketIndex.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIndexField.BYTE_LENGTH;
        if (!defaultSettlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += DefaultSettlementPeriodField.BYTE_LENGTH;
        if (!secondDefaultSettlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SecondDefaultSettlementPeriodField.BYTE_LENGTH;
        if (!thirdDefaultSettlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += ThirdDefaultSettlementPeriodField.BYTE_LENGTH;
        if (!competitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CompetitorPeriodField.BYTE_LENGTH;
        if (!solicitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SolicitorPeriodField.BYTE_LENGTH;
        if (!warningPercent.parse(data, cursor)) {
            return false;
        }
        cursor += WarningPercentField.BYTE_LENGTH;
        if (!volumeFreezePercent.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFreezePercentField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!terminalIdleTime.parse(data, cursor)) {
            return false;
        }
        cursor += TerminalIdleTimeField.BYTE_LENGTH;
        if (!boardLotQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BoardLotQuantityField.BYTE_LENGTH;
        if (!tickSize.parse(data, cursor)) {
            return false;
        }
        cursor += TickSizeField.BYTE_LENGTH;
        if (!maximumGtcDays.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumGtcDaysField.BYTE_LENGTH;
        if (!securityEligibleIndicators.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += securityEligibleIndicators.byteLength();
        if (!disclosedQuantityPercentAllowed.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedQuantityPercentAllowedField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = normal.encode(data, cursor);
        cursor = oddlot.encode(data, cursor);
        cursor = spot.encode(data, cursor);
        cursor = auction.encode(data, cursor);
        cursor = callAuction1.encode(data, cursor);
        cursor = callAuction2.encode(data, cursor);
        cursor = marketIndex.encode(data, cursor);
        cursor = defaultSettlementPeriod.encode(data, cursor);
        cursor = secondDefaultSettlementPeriod.encode(data, cursor);
        cursor = thirdDefaultSettlementPeriod.encode(data, cursor);
        cursor = competitorPeriod.encode(data, cursor);
        cursor = solicitorPeriod.encode(data, cursor);
        cursor = warningPercent.encode(data, cursor);
        cursor = volumeFreezePercent.encode(data, cursor);
        if (buffer != null && buffer.length >= 32) {
            System.arraycopy(buffer, 30, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = terminalIdleTime.encode(data, cursor);
        cursor = boardLotQuantity.encode(data, cursor);
        cursor = tickSize.encode(data, cursor);
        cursor = maximumGtcDays.encode(data, cursor);
        cursor = securityEligibleIndicators.encode(data, cursor);
        cursor = disclosedQuantityPercentAllowed.encode(data, cursor);
        if (buffer != null && buffer.length >= 54) {
            System.arraycopy(buffer, 48, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        securityEligibleIndicators.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "Normal" -> Optional.of(normal);
            case "Oddlot" -> Optional.of(oddlot);
            case "Spot" -> Optional.of(spot);
            case "Auction" -> Optional.of(auction);
            case "CallAuction1" -> Optional.of(callAuction1);
            case "CallAuction2" -> Optional.of(callAuction2);
            case "MarketIndex" -> Optional.of(marketIndex);
            case "DefaultSettlementPeriod" -> Optional.of(defaultSettlementPeriod);
            case "SecondDefaultSettlementPeriod" -> Optional.of(secondDefaultSettlementPeriod);
            case "ThirdDefaultSettlementPeriod" -> Optional.of(thirdDefaultSettlementPeriod);
            case "CompetitorPeriod" -> Optional.of(competitorPeriod);
            case "SolicitorPeriod" -> Optional.of(solicitorPeriod);
            case "WarningPercent" -> Optional.of(warningPercent);
            case "VolumeFreezePercent" -> Optional.of(volumeFreezePercent);
            case "TerminalIdleTime" -> Optional.of(terminalIdleTime);
            case "BoardLotQuantity" -> Optional.of(boardLotQuantity);
            case "TickSize" -> Optional.of(tickSize);
            case "MaximumGtcDays" -> Optional.of(maximumGtcDays);
            case "DisclosedQuantityPercentAllowed" -> Optional.of(disclosedQuantityPercentAllowed);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SystemInformationMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof SystemInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
