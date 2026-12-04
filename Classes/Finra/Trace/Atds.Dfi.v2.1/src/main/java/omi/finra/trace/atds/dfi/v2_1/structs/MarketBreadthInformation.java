package omi.finra.trace.atds.dfi.v2_1.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.finra.trace.atds.dfi.v2_1.fields.AdvancesAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.AdvancesFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.AdvancesFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.AdvancesFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.fields.DeclinesAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.DeclinesFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.DeclinesFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.DeclinesFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekHighAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekHighFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekHighFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekHighFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekLowAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekLowFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekLowFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.FiftyTwoWeekLowFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalSecuritiesTradedAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalSecuritiesTradedFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalSecuritiesTradedFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalSecuritiesTradedFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalVolumeAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalVolumeFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalVolumeFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.TotalVolumeFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.fields.UnchangedAllSecuritiesField;
import omi.finra.trace.atds.dfi.v2_1.fields.UnchangedFannieMaeField;
import omi.finra.trace.atds.dfi.v2_1.fields.UnchangedFhlbField;
import omi.finra.trace.atds.dfi.v2_1.fields.UnchangedFreddieMacField;
import omi.finra.trace.atds.dfi.v2_1.types.Field;
import omi.finra.trace.atds.dfi.v2_1.types.GroupEntry;
import omi.finra.trace.atds.dfi.v2_1.types.PrintOptions;

/**
 * The MarketBreadthInformation record a message holds.
 *
 * <p>Market Breadth Information</p>
 */
public final class MarketBreadthInformation implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 196;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketBreadthInformation";

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedAllSecuritiesField totalSecuritiesTradedAllSecurities = new TotalSecuritiesTradedAllSecuritiesField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedFreddieMacField totalSecuritiesTradedFreddieMac = new TotalSecuritiesTradedFreddieMacField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedFannieMaeField totalSecuritiesTradedFannieMae = new TotalSecuritiesTradedFannieMaeField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedFhlbField totalSecuritiesTradedFhlb = new TotalSecuritiesTradedFhlbField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesAllSecuritiesField advancesAllSecurities = new AdvancesAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesFreddieMacField advancesFreddieMac = new AdvancesFreddieMacField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesFannieMaeField advancesFannieMae = new AdvancesFannieMaeField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesFhlbField advancesFhlb = new AdvancesFhlbField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesAllSecuritiesField declinesAllSecurities = new DeclinesAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesFreddieMacField declinesFreddieMac = new DeclinesFreddieMacField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesFannieMaeField declinesFannieMae = new DeclinesFannieMaeField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesFhlbField declinesFhlb = new DeclinesFhlbField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedAllSecuritiesField unchangedAllSecurities = new UnchangedAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedFreddieMacField unchangedFreddieMac = new UnchangedFreddieMacField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedFannieMaeField unchangedFannieMae = new UnchangedFannieMaeField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedFhlbField unchangedFhlb = new UnchangedFhlbField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighAllSecuritiesField fiftyTwoWeekHighAllSecurities = new FiftyTwoWeekHighAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighFreddieMacField fiftyTwoWeekHighFreddieMac = new FiftyTwoWeekHighFreddieMacField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighFannieMaeField fiftyTwoWeekHighFannieMae = new FiftyTwoWeekHighFannieMaeField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighFhlbField fiftyTwoWeekHighFhlb = new FiftyTwoWeekHighFhlbField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowAllSecuritiesField fiftyTwoWeekLowAllSecurities = new FiftyTwoWeekLowAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowFreddieMacField fiftyTwoWeekLowFreddieMac = new FiftyTwoWeekLowFreddieMacField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowFannieMaeField fiftyTwoWeekLowFannieMae = new FiftyTwoWeekLowFannieMaeField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowFhlbField fiftyTwoWeekLowFhlb = new FiftyTwoWeekLowFhlbField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeAllSecuritiesField totalVolumeAllSecurities = new TotalVolumeAllSecuritiesField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeFreddieMacField totalVolumeFreddieMac = new TotalVolumeFreddieMacField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeFannieMaeField totalVolumeFannieMae = new TotalVolumeFannieMaeField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeFhlbField totalVolumeFhlb = new TotalVolumeFhlbField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(totalSecuritiesTradedAllSecurities, totalSecuritiesTradedFreddieMac, totalSecuritiesTradedFannieMae, totalSecuritiesTradedFhlb, advancesAllSecurities, advancesFreddieMac, advancesFannieMae, advancesFhlb, declinesAllSecurities, declinesFreddieMac, declinesFannieMae, declinesFhlb, unchangedAllSecurities, unchangedFreddieMac, unchangedFannieMae, unchangedFhlb, fiftyTwoWeekHighAllSecurities, fiftyTwoWeekHighFreddieMac, fiftyTwoWeekHighFannieMae, fiftyTwoWeekHighFhlb, fiftyTwoWeekLowAllSecurities, fiftyTwoWeekLowFreddieMac, fiftyTwoWeekLowFannieMae, fiftyTwoWeekLowFhlb, totalVolumeAllSecurities, totalVolumeFreddieMac, totalVolumeFannieMae, totalVolumeFhlb);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedAllSecurities field
     */
    public TotalSecuritiesTradedAllSecuritiesField totalSecuritiesTradedAllSecurities() {
        return totalSecuritiesTradedAllSecurities;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedFreddieMac field
     */
    public TotalSecuritiesTradedFreddieMacField totalSecuritiesTradedFreddieMac() {
        return totalSecuritiesTradedFreddieMac;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedFannieMae field
     */
    public TotalSecuritiesTradedFannieMaeField totalSecuritiesTradedFannieMae() {
        return totalSecuritiesTradedFannieMae;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedFhlb field
     */
    public TotalSecuritiesTradedFhlbField totalSecuritiesTradedFhlb() {
        return totalSecuritiesTradedFhlb;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesAllSecurities field
     */
    public AdvancesAllSecuritiesField advancesAllSecurities() {
        return advancesAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesFreddieMac field
     */
    public AdvancesFreddieMacField advancesFreddieMac() {
        return advancesFreddieMac;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesFannieMae field
     */
    public AdvancesFannieMaeField advancesFannieMae() {
        return advancesFannieMae;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesFhlb field
     */
    public AdvancesFhlbField advancesFhlb() {
        return advancesFhlb;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesAllSecurities field
     */
    public DeclinesAllSecuritiesField declinesAllSecurities() {
        return declinesAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesFreddieMac field
     */
    public DeclinesFreddieMacField declinesFreddieMac() {
        return declinesFreddieMac;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesFannieMae field
     */
    public DeclinesFannieMaeField declinesFannieMae() {
        return declinesFannieMae;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesFhlb field
     */
    public DeclinesFhlbField declinesFhlb() {
        return declinesFhlb;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedAllSecurities field
     */
    public UnchangedAllSecuritiesField unchangedAllSecurities() {
        return unchangedAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedFreddieMac field
     */
    public UnchangedFreddieMacField unchangedFreddieMac() {
        return unchangedFreddieMac;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedFannieMae field
     */
    public UnchangedFannieMaeField unchangedFannieMae() {
        return unchangedFannieMae;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedFhlb field
     */
    public UnchangedFhlbField unchangedFhlb() {
        return unchangedFhlb;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighAllSecurities field
     */
    public FiftyTwoWeekHighAllSecuritiesField fiftyTwoWeekHighAllSecurities() {
        return fiftyTwoWeekHighAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighFreddieMac field
     */
    public FiftyTwoWeekHighFreddieMacField fiftyTwoWeekHighFreddieMac() {
        return fiftyTwoWeekHighFreddieMac;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighFannieMae field
     */
    public FiftyTwoWeekHighFannieMaeField fiftyTwoWeekHighFannieMae() {
        return fiftyTwoWeekHighFannieMae;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighFhlb field
     */
    public FiftyTwoWeekHighFhlbField fiftyTwoWeekHighFhlb() {
        return fiftyTwoWeekHighFhlb;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowAllSecurities field
     */
    public FiftyTwoWeekLowAllSecuritiesField fiftyTwoWeekLowAllSecurities() {
        return fiftyTwoWeekLowAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowFreddieMac field
     */
    public FiftyTwoWeekLowFreddieMacField fiftyTwoWeekLowFreddieMac() {
        return fiftyTwoWeekLowFreddieMac;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowFannieMae field
     */
    public FiftyTwoWeekLowFannieMaeField fiftyTwoWeekLowFannieMae() {
        return fiftyTwoWeekLowFannieMae;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowFhlb field
     */
    public FiftyTwoWeekLowFhlbField fiftyTwoWeekLowFhlb() {
        return fiftyTwoWeekLowFhlb;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeAllSecurities field
     */
    public TotalVolumeAllSecuritiesField totalVolumeAllSecurities() {
        return totalVolumeAllSecurities;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeFreddieMac field
     */
    public TotalVolumeFreddieMacField totalVolumeFreddieMac() {
        return totalVolumeFreddieMac;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeFannieMae field
     */
    public TotalVolumeFannieMaeField totalVolumeFannieMae() {
        return totalVolumeFannieMae;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeFhlb field
     */
    public TotalVolumeFhlbField totalVolumeFhlb() {
        return totalVolumeFhlb;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!totalSecuritiesTradedAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedAllSecuritiesField.BYTE_LENGTH;
        if (!totalSecuritiesTradedFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedFreddieMacField.BYTE_LENGTH;
        if (!totalSecuritiesTradedFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedFannieMaeField.BYTE_LENGTH;
        if (!totalSecuritiesTradedFhlb.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedFhlbField.BYTE_LENGTH;
        if (!advancesAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesAllSecuritiesField.BYTE_LENGTH;
        if (!advancesFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesFreddieMacField.BYTE_LENGTH;
        if (!advancesFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesFannieMaeField.BYTE_LENGTH;
        if (!advancesFhlb.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesFhlbField.BYTE_LENGTH;
        if (!declinesAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesAllSecuritiesField.BYTE_LENGTH;
        if (!declinesFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesFreddieMacField.BYTE_LENGTH;
        if (!declinesFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesFannieMaeField.BYTE_LENGTH;
        if (!declinesFhlb.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesFhlbField.BYTE_LENGTH;
        if (!unchangedAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedAllSecuritiesField.BYTE_LENGTH;
        if (!unchangedFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedFreddieMacField.BYTE_LENGTH;
        if (!unchangedFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedFannieMaeField.BYTE_LENGTH;
        if (!unchangedFhlb.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedFhlbField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighAllSecuritiesField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighFreddieMacField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighFannieMaeField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighFhlb.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighFhlbField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowAllSecuritiesField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowFreddieMacField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowFannieMaeField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowFhlb.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowFhlbField.BYTE_LENGTH;
        if (!totalVolumeAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeAllSecuritiesField.BYTE_LENGTH;
        if (!totalVolumeFreddieMac.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeFreddieMacField.BYTE_LENGTH;
        if (!totalVolumeFannieMae.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeFannieMaeField.BYTE_LENGTH;
        return totalVolumeFhlb.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = totalSecuritiesTradedAllSecurities.encode(data, cursor);
        cursor = totalSecuritiesTradedFreddieMac.encode(data, cursor);
        cursor = totalSecuritiesTradedFannieMae.encode(data, cursor);
        cursor = totalSecuritiesTradedFhlb.encode(data, cursor);
        cursor = advancesAllSecurities.encode(data, cursor);
        cursor = advancesFreddieMac.encode(data, cursor);
        cursor = advancesFannieMae.encode(data, cursor);
        cursor = advancesFhlb.encode(data, cursor);
        cursor = declinesAllSecurities.encode(data, cursor);
        cursor = declinesFreddieMac.encode(data, cursor);
        cursor = declinesFannieMae.encode(data, cursor);
        cursor = declinesFhlb.encode(data, cursor);
        cursor = unchangedAllSecurities.encode(data, cursor);
        cursor = unchangedFreddieMac.encode(data, cursor);
        cursor = unchangedFannieMae.encode(data, cursor);
        cursor = unchangedFhlb.encode(data, cursor);
        cursor = fiftyTwoWeekHighAllSecurities.encode(data, cursor);
        cursor = fiftyTwoWeekHighFreddieMac.encode(data, cursor);
        cursor = fiftyTwoWeekHighFannieMae.encode(data, cursor);
        cursor = fiftyTwoWeekHighFhlb.encode(data, cursor);
        cursor = fiftyTwoWeekLowAllSecurities.encode(data, cursor);
        cursor = fiftyTwoWeekLowFreddieMac.encode(data, cursor);
        cursor = fiftyTwoWeekLowFannieMae.encode(data, cursor);
        cursor = fiftyTwoWeekLowFhlb.encode(data, cursor);
        cursor = totalVolumeAllSecurities.encode(data, cursor);
        cursor = totalVolumeFreddieMac.encode(data, cursor);
        cursor = totalVolumeFannieMae.encode(data, cursor);
        cursor = totalVolumeFhlb.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "TotalSecuritiesTradedAllSecurities" -> Optional.of(totalSecuritiesTradedAllSecurities);
            case "TotalSecuritiesTradedFreddieMac" -> Optional.of(totalSecuritiesTradedFreddieMac);
            case "TotalSecuritiesTradedFannieMae" -> Optional.of(totalSecuritiesTradedFannieMae);
            case "TotalSecuritiesTradedFhlb" -> Optional.of(totalSecuritiesTradedFhlb);
            case "AdvancesAllSecurities" -> Optional.of(advancesAllSecurities);
            case "AdvancesFreddieMac" -> Optional.of(advancesFreddieMac);
            case "AdvancesFannieMae" -> Optional.of(advancesFannieMae);
            case "AdvancesFhlb" -> Optional.of(advancesFhlb);
            case "DeclinesAllSecurities" -> Optional.of(declinesAllSecurities);
            case "DeclinesFreddieMac" -> Optional.of(declinesFreddieMac);
            case "DeclinesFannieMae" -> Optional.of(declinesFannieMae);
            case "DeclinesFhlb" -> Optional.of(declinesFhlb);
            case "UnchangedAllSecurities" -> Optional.of(unchangedAllSecurities);
            case "UnchangedFreddieMac" -> Optional.of(unchangedFreddieMac);
            case "UnchangedFannieMae" -> Optional.of(unchangedFannieMae);
            case "UnchangedFhlb" -> Optional.of(unchangedFhlb);
            case "FiftyTwoWeekHighAllSecurities" -> Optional.of(fiftyTwoWeekHighAllSecurities);
            case "FiftyTwoWeekHighFreddieMac" -> Optional.of(fiftyTwoWeekHighFreddieMac);
            case "FiftyTwoWeekHighFannieMae" -> Optional.of(fiftyTwoWeekHighFannieMae);
            case "FiftyTwoWeekHighFhlb" -> Optional.of(fiftyTwoWeekHighFhlb);
            case "FiftyTwoWeekLowAllSecurities" -> Optional.of(fiftyTwoWeekLowAllSecurities);
            case "FiftyTwoWeekLowFreddieMac" -> Optional.of(fiftyTwoWeekLowFreddieMac);
            case "FiftyTwoWeekLowFannieMae" -> Optional.of(fiftyTwoWeekLowFannieMae);
            case "FiftyTwoWeekLowFhlb" -> Optional.of(fiftyTwoWeekLowFhlb);
            case "TotalVolumeAllSecurities" -> Optional.of(totalVolumeAllSecurities);
            case "TotalVolumeFreddieMac" -> Optional.of(totalVolumeFreddieMac);
            case "TotalVolumeFannieMae" -> Optional.of(totalVolumeFannieMae);
            case "TotalVolumeFhlb" -> Optional.of(totalVolumeFhlb);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketBreadthInformation message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof MarketBreadthInformation message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
